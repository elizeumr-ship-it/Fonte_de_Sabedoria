package com.fontedesabedoria.app.share

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import com.fontedesabedoria.app.data.Proverb
import java.io.File
import java.io.FileOutputStream

/**
 * Constantes e regras puras de layout e nomenclatura do cartão compartilhável (1080x1350 px).
 */
object ProverbImageSpec {
    const val WIDTH = 1080
    const val HEIGHT = 1350
    const val HORIZONTAL_TEXT_PADDING = 130f
    const val MAX_TEXT_WIDTH = (WIDTH - (HORIZONTAL_TEXT_PADDING * 2)).toInt()
    const val MAX_TEXT_HEIGHT = 590
    const val MAX_FONT_SIZE_PX = 62f
    const val MIN_FONT_SIZE_PX = 30f
    const val FONT_STEP_PX = 2f
    const val LINE_SPACING_MULTIPLIER = 1.34f
    const val CACHE_SUBDIR = "shared_proverbs"
    const val APP_SIGNATURE = "Fonte de Sabedoria"
    const val FILE_RETENTION_MS = 24L * 60L * 60L * 1000L

    /**
     * Seleciona o maior tamanho de fonte dentro do intervalo permitido cuja altura medida caiba em [maxHeight].
     */
    fun chooseFontSize(
        maxWidth: Int = MAX_TEXT_WIDTH,
        maxHeight: Int = MAX_TEXT_HEIGHT,
        maxSize: Float = MAX_FONT_SIZE_PX,
        minSize: Float = MIN_FONT_SIZE_PX,
        step: Float = FONT_STEP_PX,
        measureHeight: (fontSize: Float, width: Int) -> Int
    ): Float {
        var candidate = maxSize
        while (candidate > minSize) {
            if (measureHeight(candidate, maxWidth) <= maxHeight) {
                return candidate
            }
            candidate -= step
        }
        return minSize
    }

    /**
     * Gera um nome de arquivo seguro e único no cache para evitar colisões ao compartilhar em sequência.
     */
    fun buildCacheFileName(proverb: Proverb, timestampMs: Long): String {
        return "proverbio_${proverb.chapter}_${proverb.verse}_$timestampMs.png"
    }
}

/**
 * Renderiza um cartão de provérbio em alta qualidade (1080x1350 px) usando Android Canvas.
 */
object ProverbImageGenerator {

    private val BgTopColor = Color.parseColor("#0B1A26")
    private val BgMidColor = Color.parseColor("#13313C")
    private val BgBottomColor = Color.parseColor("#09151E")
    private val GoldAccent = Color.parseColor("#D4AF6A")
    private val GoldSoftText = Color.parseColor("#E8CA86")
    private val IvoryText = Color.parseColor("#F8F4EC")
    private val SignatureText = Color.parseColor("#B8F5EFE2")

    fun createProverbBitmap(proverb: Proverb): Bitmap {
        val bitmap = Bitmap.createBitmap(
            ProverbImageSpec.WIDTH,
            ProverbImageSpec.HEIGHT,
            Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(bitmap)

        drawBackground(canvas)
        drawFrame(canvas)
        drawThemeBadge(canvas, proverb.theme.displayName)
        drawContentBlock(canvas, proverb)
        drawFooterSignature(canvas)

        return bitmap
    }

    fun saveProverbImageToCache(context: Context, proverb: Proverb): File {
        val cacheFolder = File(context.cacheDir, ProverbImageSpec.CACHE_SUBDIR).apply {
            if (!exists()) {
                mkdirs()
            }
        }
        pruneOldCacheFiles(cacheFolder, nowMs = System.currentTimeMillis())

        val outputFile = File(
            cacheFolder,
            ProverbImageSpec.buildCacheFileName(proverb, System.currentTimeMillis())
        )
        val bitmap = createProverbBitmap(proverb)
        try {
            FileOutputStream(outputFile).use { stream ->
                check(bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)) {
                    "Falha ao comprimir bitmap do provérbio"
                }
            }
        } finally {
            bitmap.recycle()
        }
        return outputFile
    }

    private fun pruneOldCacheFiles(folder: File, nowMs: Long) {
        val files = folder.listFiles() ?: return
        files.forEach { file ->
            if (file.isFile && nowMs - file.lastModified() > ProverbImageSpec.FILE_RETENTION_MS) {
                file.delete()
            }
        }
    }

    private fun drawBackground(canvas: Canvas) {
        val w = ProverbImageSpec.WIDTH.toFloat()
        val h = ProverbImageSpec.HEIGHT.toFloat()

        // Gradiente diagonal suave em azul-marinho profundo e petróleo
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, w * 0.85f, h,
                intArrayOf(BgTopColor, BgMidColor, BgBottomColor),
                floatArrayOf(0f, 0.48f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, w, h, bgPaint)

        // Halo dourado muito suave no centro superior para dar profundidade
        val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                w * 0.5f, h * 0.38f, w * 0.62f,
                intArrayOf(
                    Color.argb(38, 212, 175, 106),
                    Color.argb(14, 142, 211, 205),
                    Color.TRANSPARENT
                ),
                floatArrayOf(0f, 0.52f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, w, h, glowPaint)

        // Vinheta discreta nas bordas inferiores
        val bottomGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                w * 0.5f, h * 0.96f, w * 0.58f,
                intArrayOf(
                    Color.argb(26, 212, 175, 106),
                    Color.TRANSPARENT
                ),
                floatArrayOf(0f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, w, h, bottomGlowPaint)
    }

    private fun drawFrame(canvas: Canvas) {
        val w = ProverbImageSpec.WIDTH.toFloat()
        val h = ProverbImageSpec.HEIGHT.toFloat()

        val outerRect = RectF(50f, 50f, w - 50f, h - 50f)
        val outerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2.2f
            color = Color.argb(90, 212, 175, 106)
        }
        canvas.drawRoundRect(outerRect, 34f, 34f, outerPaint)

        val innerRect = RectF(68f, 68f, w - 68f, h - 68f)
        val innerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.2f
            color = Color.argb(40, 248, 244, 236)
        }
        canvas.drawRoundRect(innerRect, 24f, 24f, innerPaint)
    }

    private fun drawThemeBadge(canvas: Canvas, themeName: String) {
        val label = themeName.uppercase()
        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = GoldSoftText
            textSize = 23f
            letterSpacing = 0.14f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            textAlign = Paint.Align.CENTER
        }
        val textWidth = textPaint.measureText(label)
        val padH = 34f
        val pillWidth = textWidth + padH * 2f
        val pillHeight = 54f
        val centerX = ProverbImageSpec.WIDTH / 2f
        val topY = 128f
        val pillRect = RectF(
            centerX - pillWidth / 2f,
            topY,
            centerX + pillWidth / 2f,
            topY + pillHeight
        )

        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.argb(28, 212, 175, 106)
        }
        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
            color = Color.argb(85, 212, 175, 106)
        }
        canvas.drawRoundRect(pillRect, pillHeight / 2f, pillHeight / 2f, fillPaint)
        canvas.drawRoundRect(pillRect, pillHeight / 2f, pillHeight / 2f, strokePaint)

        val fontMetrics = textPaint.fontMetrics
        val textBaseline = pillRect.centerY() - (fontMetrics.ascent + fontMetrics.descent) / 2f
        canvas.drawText(label, centerX, textBaseline, textPaint)
    }

    private fun drawContentBlock(canvas: Canvas, proverb: Proverb) {
        val centerX = ProverbImageSpec.WIDTH / 2f
        val maxTextWidth = ProverbImageSpec.MAX_TEXT_WIDTH

        // Prepara TextPaint para o corpo do versículo com ajuste dinâmico de fonte
        val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = IvoryText
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        }

        val optimalSize = ProverbImageSpec.chooseFontSize(
            maxWidth = maxTextWidth,
            maxHeight = ProverbImageSpec.MAX_TEXT_HEIGHT
        ) { fontSize, width ->
            textPaint.textSize = fontSize
            buildStaticLayout(proverb.text, textPaint, width).height
        }
        textPaint.textSize = optimalSize
        val textLayout = buildStaticLayout(proverb.text, textPaint, maxTextWidth)

        // Métricas dos elementos do bloco central para centralização vertical equilibrada
        val quotePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(175, 212, 175, 106)
            textSize = 185f
            typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
            textAlign = Paint.Align.CENTER
        }
        val quoteBlockHeight = 96f
        val gapAfterQuote = 28f
        val gapBeforeDivider = 52f
        val dividerHeight = 3f
        val gapAfterDivider = 46f

        val refPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = GoldSoftText
            textSize = 40f
            letterSpacing = 0.04f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val refHeight = refPaint.descent() - refPaint.ascent()

        val totalBlockHeight = quoteBlockHeight +
            gapAfterQuote +
            textLayout.height +
            gapBeforeDivider +
            dividerHeight +
            gapAfterDivider +
            refHeight

        // Zona central disponível entre o badge do tema (y ~ 200) e o rodapé (y ~ 1150)
        val areaTop = 220f
        val areaBottom = 1135f
        val blockStartY = areaTop + ((areaBottom - areaTop) - totalBlockHeight) / 2f

        // 1. Aspas decorativas sutis no topo do bloco
        val quoteBaseline = blockStartY + quoteBlockHeight + 34f
        canvas.drawText("\u201C", centerX, quoteBaseline, quotePaint)

        // 2. Texto do provérbio centralizado com quebra automática
        val textTopY = blockStartY + quoteBlockHeight + gapAfterQuote
        canvas.save()
        canvas.translate(ProverbImageSpec.HORIZONTAL_TEXT_PADDING, textTopY)
        textLayout.draw(canvas)
        canvas.restore()

        // 3. Divisor horizontal dourado delicado
        val dividerY = textTopY + textLayout.height + gapBeforeDivider
        val dividerHalfWidth = 64f
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(150, 212, 175, 106)
            strokeWidth = dividerHeight
            strokeCap = Paint.Cap.ROUND
        }
        canvas.drawLine(
            centerX - dividerHalfWidth,
            dividerY,
            centerX + dividerHalfWidth,
            dividerY,
            dividerPaint
        )

        // Pequeno losango central no divisor para acabamento refinado
        val diamondSize = 6f
        val diamondPath = Path().apply {
            moveTo(centerX, dividerY - diamondSize)
            lineTo(centerX + diamondSize, dividerY)
            lineTo(centerX, dividerY + diamondSize)
            lineTo(centerX - diamondSize, dividerY)
            close()
        }
        val diamondPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = GoldAccent
        }
        canvas.drawPath(diamondPath, diamondPaint)

        // 4. Referência bíblica abaixo do texto
        val refBaseline = dividerY + dividerHeight + gapAfterDivider - refPaint.ascent()
        canvas.drawText(proverb.reference, centerX, refBaseline, refPaint)
    }

    private fun drawFooterSignature(canvas: Canvas) {
        val centerX = ProverbImageSpec.WIDTH / 2f
        val baselineY = 1220f

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = SignatureText
            textSize = 27f
            letterSpacing = 0.08f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(ProverbImageSpec.APP_SIGNATURE, centerX, baselineY, footerPaint)

        val textHalfWidth = footerPaint.measureText(ProverbImageSpec.APP_SIGNATURE) / 2f
        val lineY = baselineY - 9f
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(75, 212, 175, 106)
            strokeWidth = 1.6f
        }
        canvas.drawLine(centerX - textHalfWidth - 52f, lineY, centerX - textHalfWidth - 20f, lineY, linePaint)
        canvas.drawLine(centerX + textHalfWidth + 20f, lineY, centerX + textHalfWidth + 52f, lineY, linePaint)
    }

    private fun buildStaticLayout(
        text: String,
        paint: TextPaint,
        maxWidth: Int
    ): StaticLayout {
        return StaticLayout.Builder
            .obtain(text, 0, text.length, paint, maxWidth)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(0f, ProverbImageSpec.LINE_SPACING_MULTIPLIER)
            .setIncludePad(false)
            .build()
    }
}
