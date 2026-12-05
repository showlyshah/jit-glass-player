package com.jitglass.player

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.media3.exoplayer.ExoPlayer

/**
 * Initial native-View UI shell. The glass styling is deliberately lightweight:
 * translucent layered surfaces and subtle outlines, without experimental
 * rendering APIs that could crash on unsupported devices.
 */
class MainActivity : Activity() {
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(9, 11, 18)
        window.navigationBarColor = Color.rgb(9, 11, 18)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(36), dp(24), dp(24))
            setBackgroundColor(Color.rgb(9, 11, 18))
        }

        page.addView(text("JIT GLASS", 13f, 0xFFB9A7FF.toInt(), true))
        page.addView(text("PLAYER", 30f, Color.WHITE, true).apply {
            setPadding(0, dp(4), 0, dp(22))
        })

        val art = TextView(this).apply {
            text = "♫"
            textSize = 76f
            gravity = Gravity.CENTER
            setTextColor(0xFFE9E4FF.toInt())
            background = roundedSurface(0x332D2A48, 34)
        }
        page.addView(art, LinearLayout.LayoutParams(dp(240), dp(240)))

        page.addView(text("Nothing playing", 21f, Color.WHITE, true).apply {
            setPadding(0, dp(28), 0, dp(5))
        })
        page.addView(text("Choose an audio file to begin", 14f, 0xFFAAA9B7.toInt(), false))

        val status = text("ENGINE  ·  Media3 / Android decoder", 12f, 0xFFBDB5E8.toInt(), true)
        status.background = roundedSurface(0x222A2940, 18)
        status.setPadding(dp(16), dp(13), dp(16), dp(13))
        val statusParams = LinearLayout.LayoutParams(-1, -2)
        statusParams.topMargin = dp(32)
        page.addView(status, statusParams)

        val note = text(
            "Codec fallback and specialist decoders are being added in stages. " +
                "A format will only be marked supported after real playback tests.",
            13f, 0xFFB6B5C2.toInt(), false
        ).apply {
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = roundedSurface(0x1FFFFFFF, 18)
        }
        val noteParams = LinearLayout.LayoutParams(-1, -2)
        noteParams.topMargin = dp(14)
        page.addView(note, noteParams)

        val spacer = View(this)
        page.addView(spacer, LinearLayout.LayoutParams(1, 0, 1f))
        val button = TextView(this).apply {
            text = "SELECT AUDIO"
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            letterSpacing = 0.08f
            gravity = Gravity.CENTER
            setTextColor(0xFF171421.toInt())
            background = roundedSurface(0xFFB9A7FF.toInt(), 24)
            setPadding(dp(24), dp(17), dp(24), dp(17))
            setOnClickListener { openAudioPicker() }
        }
        page.addView(button, LinearLayout.LayoutParams(-1, -2))
        setContentView(page)
    }

    private fun openAudioPicker() {
        val intent = android.content.Intent(android.content.Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(android.content.Intent.CATEGORY_OPENABLE)
            type = "audio/*"
        }
        startActivityForResult(intent, 101)
    }

    @Deprecated("Legacy result callback kept minimal for the starter scaffold")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: android.content.Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 101 && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            if (player == null) player = ExoPlayer.Builder(this).build()
            player?.setMediaItem(androidx.media3.common.MediaItem.fromUri(uri))
            player?.prepare()
            player?.play()
        }
    }

    override fun onDestroy() {
        player?.release()
        player = null
        super.onDestroy()
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    private fun roundedSurface(color: Int, radiusDp: Int) =
        android.graphics.drawable.GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radiusDp).toFloat()
            setStroke(dp(1), 0x44FFFFFF)
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
