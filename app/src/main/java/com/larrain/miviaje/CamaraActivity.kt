package com.larrain.miviaje

import android.Manifest
import android.content.ContentValues
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class CamaraActivity : AppCompatActivity() {

    private lateinit var imgFoto: ImageView

    private val tomarFoto = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            imgFoto.setImageBitmap(bitmap)
            guardarEnMediaStore(bitmap)
        }
    }

    private val solicitarPermiso = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) tomarFoto.launch(null)
        else Toast.makeText(this,
            "Permiso de cámara denegado", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camara)

        imgFoto = findViewById(R.id.imgFotoCapturada)

        findViewById<Button>(R.id.btnCapturarFoto).setOnClickListener {
            when {
                ContextCompat.checkSelfPermission(
                    this, Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED -> tomarFoto.launch(null)
                else -> solicitarPermiso.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun guardarEnMediaStore(bitmap: Bitmap) {
        val valores = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME,
                "conductor_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/MiViaje")
        }
        val uri = contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI, valores
        )
        uri?.let {
            contentResolver.openOutputStream(it)?.use { stream ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, stream)
            }
            Toast.makeText(this,
                "Foto guardada en galería", Toast.LENGTH_SHORT).show()
        }
    }
}