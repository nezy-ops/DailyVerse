package com.nezyops.dailyverse

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class DailyVerseWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
        super.onUpdate(context, appWidgetManager, appWidgetIds)
    }

    companion object {
        fun updateAll(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(android.content.ComponentName(context, DailyVerseWidgetProvider::class.java))
            for (id in ids) updateWidget(context, manager, id)
        }

        private fun updateWidget(context: Context, manager: AppWidgetManager, appWidgetId: Int) {
            val verse = VerseProvider.verseForToday()
            val views = RemoteViews(context.packageName, R.layout.widget_daily_verse)
            views.setTextViewText(R.id.widget_verse, "\"${verse.text}\"")
            views.setTextViewText(R.id.widget_ref, verse.reference)

            val fmt = SimpleDateFormat("EEE, d MMM", Locale.ENGLISH)
            fmt.timeZone = TimeZone.getTimeZone("Africa/Johannesburg")
            val cal = Calendar.getInstance(TimeZone.getTimeZone("Africa/Johannesburg"))
            views.setTextViewText(R.id.widget_date, fmt.format(cal.time))

            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            val pending = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            views.setOnClickPendingIntent(R.id.widget_root, pending)

            manager.updateAppWidget(appWidgetId, views)
        }
    }
}
