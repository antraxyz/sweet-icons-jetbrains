
package org.guiverso.sweeticons.icons

import com.intellij.ide.FileIconProvider
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.IconLoader
import com.intellij.openapi.vfs.VirtualFile
import javax.swing.Icon

class SweetFileIconProvider : FileIconProvider, DumbAware {

    override fun getIcon(
        file: VirtualFile,
        flags: Int,
        project: Project?
    ): Icon? {
        // Pastas serão tratadas em uma implementação separada.
        if (file.isDirectory) {
            return null
        }

        val iconPath = SweetIconMapping.iconPathForFile(
            fileName = file.name,
            fileTypeName = file.fileType.name
        ) ?: SweetIconMapping.defaultFileIconPath()
            ?: return null

        return IconLoader.getIcon(iconPath, javaClass)
    }
}
