package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class TtsPronunciationEngine(
    context: Context,
    private val onStatusChange: (Boolean) -> Unit,
    private val onSpeakingChange: (String?) -> Unit = {}
) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isReady = false
    var speechRate: Float = 0.92f
        private set

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
        } catch (_: Exception) {
            onStatusChange(false)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.UK)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.US)
            }
            tts?.setSpeechRate(speechRate)
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    onSpeakingChange(utteranceId)
                }

                override fun onDone(utteranceId: String?) {
                    onSpeakingChange(null)
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    onSpeakingChange(null)
                }

                override fun onError(utteranceId: String?, errorCode: Int) {
                    onSpeakingChange(null)
                }
            })
            isReady = true
            onStatusChange(true)
        } else {
            isReady = false
            onStatusChange(false)
        }
    }

    fun setRate(rate: Float) {
        speechRate = rate.coerceIn(0.5f, 1.4f)
        tts?.setSpeechRate(speechRate)
    }

    fun speak(text: String) {
        if (!isReady || text.isBlank()) return
        try {
            tts?.stop()
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, text)
        } catch (_: Exception) {
            onSpeakingChange(null)
        }
    }

    fun stop() {
        try {
            tts?.stop()
            onSpeakingChange(null)
        } catch (_: Exception) {
            onSpeakingChange(null)
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
            // Safely ignore shutdown error
        }
    }
}
