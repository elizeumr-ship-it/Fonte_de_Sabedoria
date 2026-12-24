package com.fontedesabedoria.app.share

import android.content.ClipData
import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.fontedesabedoria.app.data.Proverb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Helper responsável por compartilhar o provérbio como texto ou imagem estilizada via FileProvider.
 */
object ProverbShareHelper {

    fun shareText(
        context: Context,
        proverb: Proverb,
        chooserTitle: String
    ) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            putExtra(Intent.EXTRA_TEXT, proverb.formattedForSharing)
            type = "text/plain"
        }
        val chooserIntent = Intent.createChooser(sendIntent, chooserTitle)
        context.startActivity(chooserIntent)
    }

    suspend fun shareImage(
        context: Context,
        proverb: Proverb,
        chooserTitle: String
    ): Result<Unit> = runCatching {
        val imageFile = withContext(Dispatchers.IO) {
            ProverbImageGenerator.saveProverbImageToCache(context, proverb)
        }
        val contentUri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            imageFile
        )
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, contentUri)
            putExtra(Intent.EXTRA_TEXT, proverb.formattedForSharing)
            clipData = ClipData.newRawUri(proverb.reference, contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooserIntent = Intent.createChooser(sendIntent, chooserTitle).apply {
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(chooserIntent)
    }
}
