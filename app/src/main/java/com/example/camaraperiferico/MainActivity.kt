package com.example.camaraperiferico

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnAbrirCamara: Button
    private lateinit var ivFoto: ImageView
    private val CAMERA_REQUEST = 100
    private val PERMISSION_REQUEST = 101
    private var isProcessing = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAbrirCamara = findViewById(R.id.btnAbrirCamara)
        ivFoto = findViewById(R.id.ivFoto)

        btnAbrirCamara.setOnClickListener {
            if (!isProcessing) {
                isProcessing = true
                verificarPermisoYAbrirCamara()
            }
        }
    }

    private fun verificarPermisoYAbrirCamara() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) {
            abrirCamara()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                PERMISSION_REQUEST
            )
        }
    }

    private fun abrirCamara() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

        // Verificar si hay app de cámara
        val packageManager = packageManager
        if (intent.resolveActivity(packageManager) != null) {
            try {
                startActivityForResult(intent, CAMERA_REQUEST)
            } catch (e: Exception) {
                Toast.makeText(this, "Error al abrir cámara", Toast.LENGTH_SHORT).show()
                isProcessing = false
            }
        } else {
            // Para emuladores sin cámara configurada
            Toast.makeText(
                this,
                "No hay cámara disponible. Usa un dispositivo físico.",
                Toast.LENGTH_LONG
            ).show()
            isProcessing = false
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                abrirCamara()
            } else {
                Toast.makeText(this, "Permiso denegado", Toast.LENGTH_SHORT).show()
                isProcessing = false
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        isProcessing = false // Resetear la bandera

        if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK) {
            val bitmap = data?.extras?.get("data") as? Bitmap
            if (bitmap != null) {
                ivFoto.setImageBitmap(bitmap)
                Toast.makeText(this, "Foto capturada exitosamente", Toast.LENGTH_SHORT).show()
            }
        }
    }
}