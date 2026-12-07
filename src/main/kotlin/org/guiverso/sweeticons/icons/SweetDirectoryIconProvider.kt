
package org.guiverso.sweeticons.icons

import com.intellij.ide.IconProvider
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.util.IconLoader
import com.intellij.psi.PsiDirectory
import com.intellij.psi.PsiElement
import javax.swing.Icon


class SweetDirectoryIconProvider : IconProvider(), DumbAware {

    override fun getIcon(
        element: PsiElement,
        flags: Int
    ): Icon? {
        if (element !is PsiDirectory) {
            return null
        }

        val iconPath = SweetIconMapping.folderIconPath(
            expanded = false
        ) ?: return null

        return IconLoader.getIcon(iconPath, javaClass)
    }
}

