package com.drdisagree.teledrive.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.automirrored.filled.InsertDriveFile
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.VideoFile
import androidx.compose.ui.graphics.vector.ImageVector
import com.drdisagree.teledrive.core.files.MimeTypes
import com.drdisagree.teledrive.domain.model.FileCategory
import com.drdisagree.teledrive.presentation.preview.document.DocumentFormat

fun iconFor(category: FileCategory): ImageVector = when (category) {
    FileCategory.IMAGE -> Icons.Filled.Image
    FileCategory.VIDEO -> Icons.Filled.VideoFile
    FileCategory.AUDIO -> Icons.Filled.AudioFile
    FileCategory.DOCUMENT -> Icons.Filled.Description
    FileCategory.BOOK -> Icons.AutoMirrored.Filled.MenuBook
    FileCategory.ARCHIVE -> Icons.Filled.Archive
    FileCategory.APP -> Icons.Filled.Apps
    FileCategory.OTHER -> Icons.AutoMirrored.Filled.InsertDriveFile
}

fun iconFor(
    fileName: String,
    mimeType: String = MimeTypes.fromFileName(fileName),
    category: FileCategory = FileCategory.fromMimeType(mimeType, fileName)
): ImageVector {
    val extension = fileName.substringAfterLast('.', "").lowercase()
    return when {
        MimeTypes.isPdf(mimeType) || extension == "pdf" -> Icons.Filled.PictureAsPdf
        MimeTypes.isApk(mimeType, fileName) || extension in androidPackageExtensions ->
            Icons.Filled.Android
        else -> when (DocumentFormat.of(fileName)) {
            DocumentFormat.XLSX, DocumentFormat.ODS, DocumentFormat.CSV, DocumentFormat.TSV ->
                Icons.Filled.TableChart
            DocumentFormat.PPTX, DocumentFormat.ODP -> Icons.Filled.Slideshow
            DocumentFormat.EPUB -> Icons.AutoMirrored.Filled.MenuBook
            DocumentFormat.DOCX, DocumentFormat.ODT, DocumentFormat.RTF -> Icons.Filled.Description
            null -> when {
                extension in codeExtensions -> Icons.Filled.Code
                MimeTypes.isText(mimeType) || MimeTypes.isTextName(fileName) ->
                    Icons.AutoMirrored.Filled.Article
                else -> iconFor(category)
            }
        }
    }
}

private val androidPackageExtensions = setOf("aab", "apks", "apkm", "xapk", "obb")

private val codeExtensions = setOf(
    "json", "jsonc", "xml", "yaml", "yml", "toml", "ini", "html", "htm", "css", "scss", "less",
    "js", "mjs", "cjs", "jsx", "tsx", "dart", "py", "java", "kt", "kts", "swift", "c", "h", "cpp",
    "hpp", "cc", "cs", "go", "rs", "rb", "php", "sh", "bash", "zsh", "fish", "bat", "cmd", "ps1",
    "sql", "gradle", "lua", "r", "pl", "scala", "groovy", "vue", "svelte", "proto", "graphql", "gql"
)
