package com.nezyops.dailyverse

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import java.util.Calendar
import java.util.TimeZone

class WidgetRefreshReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        DailyVerseWidgetProvider.updateAll(context)
        scheduleMidnight(context)
    }

    companion object {
        fun scheduleMidnight(context: Context) {
            val alarm = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, WidgetRefreshReceiver::class.java).apply {
                action = "com.nezyops.dailyverse.REFRESH"
            }
            val pending = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            val cal = Calendar.getInstance(TimeZone.getTimeZone("Africa/Johannesburg")).apply {
                add(Calendar.DAY_OF_YEAR, 1)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            // inexact set() - battery friendly, no exact-alarm permission needed
            alarm.set(AlarmManager.RTC_WAKEUP, cal.timeInMillis, pending)
        }
    }
}
