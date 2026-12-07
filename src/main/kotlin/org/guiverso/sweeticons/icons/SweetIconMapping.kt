
package org.guiverso.sweeticons.icons

import com.google.gson.JsonObject
import com.google.gson.JsonParser

internal object SweetIconMapping {

    private const val RESOURCE =
        "/mappings/sweet-vscode-icon-theme.json"

    private val theme: JsonObject by lazy {
        val stream = javaClass.getResourceAsStream(RESOURCE)
            ?: error("Sweet Icons mapping file not found: $RESOURCE")

        stream.bufferedReader().use { reader ->
            JsonParser.parseReader(reader).asJsonObject
        }
    }

    private val definitions: JsonObject
        get() = theme.getAsJsonObject("iconDefinitions")

    fun iconPathForFile(
        fileName: String,
        fileTypeName: String? = null
    ): String? {
        val normalizedName = fileName.lowercase()

        // 1. Nome completo do arquivo tem prioridade.
        findMapping("fileNames", normalizedName)?.let {
            return resolveIconPath(it)
        }

        // 2. Extensões, priorizando extensões compostas.
        val extensions = theme.getAsJsonObject("fileExtensions")

        val extension = extensions.entrySet()
            .map { it.key }
            .sortedByDescending { it.length }
            .firstOrNull { normalizedName.endsWith(".$it") }

        if (extension != null) {
            extensions.get(extension).asString.let {
                return resolveIconPath(it)
            }
        }

        // 3. Tipo de arquivo da IDE como aproximação de languageId.
        if (fileTypeName != null) {
            findMapping("languageIds", fileTypeName.lowercase())?.let {
                return resolveIconPath(it)
            }
        }

        return null
    }

    fun defaultFileIconPath(): String? =
        theme.get("file")?.asString?.let(::resolveIconPath)

    fun folderIconPath(expanded: Boolean): String? {
        val key = if (expanded) "folderExpanded" else "folder"

        return theme.get(key)?.asString?.let(::resolveIconPath)
    }

    private fun findMapping(
        section: String,
        key: String
    ): String? {
        return theme.getAsJsonObject(section)
            ?.get(key)
            ?.asString
    }

    private fun resolveIconPath(definitionId: String): String? {
        val definition = definitions.get(definitionId)
            ?: return null

        val originalPath = definition.asJsonObject
            .get("iconPath")
            ?.asString
            ?: return null

        val fileName = originalPath.substringAfterLast("/")
            .replace("_dark.svg", ".svg")
            .replace("_light.svg", ".svg")

        return "/icons/$fileName"
    }
}
