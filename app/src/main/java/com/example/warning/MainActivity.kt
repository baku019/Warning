package com.example.warning

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var player: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val mp = MediaPlayer.create(this, R.raw.warning)
        if (mp == null) {
            finish()
            return
        }
        player = mp
        mp.setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
        )
        mp.setOnCompletionListener {
            it.release()
            player = null
            finish()
        }
        mp.start()
    }

    override fun onDestroy() {
        player?.release()
        super.onDestroy()
    }
}
