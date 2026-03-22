package com.iacc.airlines.amparo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // se inicia la primera alerta a los 5 segundos
        val inicial = OneTimeWorkRequestBuilder<AlertaWorker>()
            .setInitialDelay(5, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(inicial)

        // se Configura el botón del diseño
        val btnVuelos = findViewById<Button>(R.id.btnVerVuelos)
        btnVuelos.setOnClickListener {
            Toast.makeText(this, "Conectando con IACC Airlines...", Toast.LENGTH_SHORT).show()
        }
    }
}