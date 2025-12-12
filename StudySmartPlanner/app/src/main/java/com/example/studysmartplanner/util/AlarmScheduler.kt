package com.example.studysmartplanner.util

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.concurrent.TimeUnit

object AlarmScheduler {

    private const val EXTRA_LABEL = "extra_due_label"
    private const val EXTRA_TITLE = "extra_task_title"
    private const val EXTRA_ID = "extra_task_id"

    private val REMINDERS = listOf(
        Triple(7L, TimeUnit.DAYS, "is due in 7 days"),
        Triple(1L, TimeUnit.DAYS, "is due tomorrow"),
        Triple(1L, TimeUnit.HOURS, "is due in 1 hour"),
        Triple(30L, TimeUnit.MINUTES, "is due in 30 minutes"),
        Triple(1L, TimeUnit.MINUTES, "is due in 1 minute")
    )

    fun scheduleAllReminders(context: Context, taskId: String, title: String, dueAtMillis: Long) {
        cancelAllReminders(context, taskId)
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val now = System.currentTimeMillis()

        // Early reminders
        for ((amount, unit, label) in REMINDERS) {
            val offset = unit.toMillis(amount)
            val trigger = dueAtMillis - offset
            if (trigger > now) {
                val requestCode = uniqueRequestCode(taskId, offset)
                val pi = makePendingIntent(context, taskId, title, label, requestCode)
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, trigger, pi)
            }
        }

        // Final "due now" alarm
        if (dueAtMillis > now) {
            val dueRequestCode = uniqueRequestCode(taskId, 0L)
            val duePi = makePendingIntent(context, taskId, title, "⏰ is due now", dueRequestCode)
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, dueAtMillis, duePi)
        }
    }

    fun cancelAllReminders(context: Context, taskId: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        for ((amount, unit, _) in REMINDERS) {
            val offset = unit.toMillis(amount)
            val requestCode = uniqueRequestCode(taskId, offset)
            val pi = makePendingIntent(context, taskId, "", "", requestCode, doNotCreate = true)
            alarmManager.cancel(pi)
        }
        val dueRequestCode = uniqueRequestCode(taskId, 0L)
        val duePi = makePendingIntent(context, taskId, "", "", dueRequestCode, doNotCreate = true)
        alarmManager.cancel(duePi)
    }

    private fun makePendingIntent(
        context: Context,
        taskId: String,
        title: String,
        label: String,
        requestCode: Int,
        doNotCreate: Boolean = false
    ): PendingIntent {
        val intent = Intent(context, TaskAlarmReceiver::class.java).apply {
            putExtra(EXTRA_ID, taskId)
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_LABEL, label)
        }

        val flags = if (doNotCreate)
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        else
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE

        return PendingIntent.getBroadcast(context, requestCode, intent, flags)
            ?: PendingIntent.getBroadcast(
                context, requestCode, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
    }

    private fun uniqueRequestCode(taskId: String, offsetMillis: Long): Int {
        val h1 = taskId.hashCode()
        val h2 = (offsetMillis xor (offsetMillis ushr 32)).toInt()
        return h1 * 31 + h2
    }

    // Convenience functions
    fun scheduleTaskReminder(context: Context, taskId: String, title: String, dueAt: Long) {
        scheduleAllReminders(context, taskId, title, dueAt)
    }

    fun scheduleDueNotification(context: Context, taskId: String, title: String, dueAt: Long) {
        scheduleAllReminders(context, taskId, title, dueAt)
    }
}
