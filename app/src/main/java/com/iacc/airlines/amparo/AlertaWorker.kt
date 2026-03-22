package com.iacc.airlines.amparo

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class AlertaWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        // Log para que ver en la consola que funciona
        Log.d("IACC_AIRLINES", "¡Buscando promociones!")

        // se lanza la notificación real
        enviarNotificacion()

        // recursividad programando la siguiente alerta para 120 segundos más
        val siguienteAlerta = OneTimeWorkRequestBuilder<AlertaWorker>()
            .setInitialDelay(120, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(applicationContext).enqueue(siguienteAlerta)

        return Result.success()
    }

    private fun enviarNotificacion() {
        val channelId = "PROMO_CHILE"
        val notificationId = 101

        val notificationManager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Crear el canal (solo se crea una vez, pero Android lo necesita siempre)
        val name = "Promociones IACC Airlines"
        val channel = NotificationChannel(channelId, name, NotificationManager.IMPORTANCE_DEFAULT)
        notificationManager.createNotificationChannel(channel)

        // Construir el aviso
        val builder = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("¡Promoción IACC Airlines!")
            .setContentText("Vuelo a Santiago por $9.990. ¡Solo por 120 segundos!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        // Lanzar la notificación
        notificationManager.notify(notificationId, builder.build())
    }
}