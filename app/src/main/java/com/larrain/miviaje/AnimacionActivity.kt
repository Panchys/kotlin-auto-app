package com.larrain.miviaje

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AnimacionActivity : AppCompatActivity() {
    private lateinit var animationDrawable: AnimationDrawable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_animacion)

        val imgAnimacion = findViewById<ImageView>(R.id.imgAnimacion)
        imgAnimacion.setBackgroundResource(R.drawable.animacion_transporte)
        animationDrawable = imgAnimacion.background as AnimationDrawable

        findViewById<Button>(R.id.btnIniciarAnimacion).setOnClickListener {
            if (animationDrawable.isRunning) {
                animationDrawable.stop()
            } else {
                animationDrawable.start()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        if (animationDrawable.isRunning) animationDrawable.stop()
    }
}