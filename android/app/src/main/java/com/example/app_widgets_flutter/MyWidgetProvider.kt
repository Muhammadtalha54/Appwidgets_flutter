package com.example.app_widgets_flutter

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class MyWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_UPDATE = "com.example.app_widgets_flutter.UPDATE_WIDGET"
        var latestValue: String = "Initial Value"
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (id in appWidgetIds) {
            updateWidgetUI(context, appWidgetManager, id)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_UPDATE) {
            val value = intent.getStringExtra("value") ?: "N/A"
            latestValue = value

            val appWidgetManager = AppWidgetManager.getInstance(context)
            val ids = appWidgetManager.getAppWidgetIds(intent.component ?: return)

            for (id in ids) {
                updateWidgetUI(context, appWidgetManager, id)
            }
        }
    }

    private fun updateWidgetUI(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
        val views = RemoteViews(context.packageName, R.layout.widget_layout)

        // Set latest value
        views.setTextViewText(R.id.widgetValue, latestValue)

        // Set emoji/icon dynamically
        views.setTextViewText(R.id.widgetEmoji, "🔥") // dynamically change if needed

        // Clicking widget opens app
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        val pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        views.setOnClickPendingIntent(R.id.widgetValue, pendingIntent)
        views.setOnClickPendingIntent(R.id.widgetEmoji, pendingIntent)

        appWidgetManager.updateAppWidget(appWidgetId, views)
    }
}
