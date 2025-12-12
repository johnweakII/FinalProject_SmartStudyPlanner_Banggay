package com.example.studysmartplanner.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.studysmartplanner.R
import com.example.studysmartplanner.ui.main.MainActivity

class TaskAlarmReceiver : BroadcastReceiver() {

    companion object {
        const val CHANNEL_ID = "task_deadline_channel"
        private const val CHANNEL_NAME = "Task Deadline Alerts"
        const val EXTRA_TASK_TITLE = "extra_task_title"
        const val EXTRA_LABEL = "extra_due_label"
        const val EXTRA_ID = "extra_task_id"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra(EXTRA_TASK_TITLE) ?: "Task Alert"
        val label = intent.getStringExtra(EXTRA_LABEL) ?: "is due now"
        val taskId = intent.getStringExtra(EXTRA_ID) ?: System.currentTimeMillis().toString()

        ensureChannel(context)

        val mainIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingMain = PendingIntent.getActivity(
            context,
            taskId.hashCode(),
            mainIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Task \"$title\"")
            .setContentText(label)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingMain)
            .build()

        val manager = context.getSystemService(NotificationManager::class.java)
        manager.notify(taskId.hashCode(), notif)
    }

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val mgr = context.getSystemService(NotificationManager::class.java)
            val ch = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alerts you when a task deadline is near"
                enableLights(true)
                enableVibration(true)
            }
            mgr.createNotificationChannel(ch)
        }
    }
}
