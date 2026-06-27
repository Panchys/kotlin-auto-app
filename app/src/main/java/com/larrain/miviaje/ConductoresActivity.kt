package com.larrain.miviaje

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ConductoresActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conductores)

        val conductores = listOf(
            Conductor("Carolina Sepulveda Rojas", R.drawable.conductor1),
            Conductor("Sebastian Munoz Cifuentes", R.drawable.conductor2),
            Conductor("Rodrigo Valenzuela Pinto", R.drawable.conductor3),
            Conductor("Valentina Herrera Castillo", R.drawable.conductor4),
            Conductor("Andres Morales Fuentes", R.drawable.conductor5),
            Conductor("Camila Riquelme Saavedra", R.drawable.conductor6)
        )

        val listView = findViewById<ListView>(R.id.listaConductores)
        listView.adapter = ConductorAdapter(this, conductores)
    }
}