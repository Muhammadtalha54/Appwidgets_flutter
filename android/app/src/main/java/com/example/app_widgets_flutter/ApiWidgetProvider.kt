package com.example.app_widgets_flutter

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.ComponentName

import android.content.Intent
import android.widget.RemoteViews
import android.util.Log

class ApiWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_REFRESH = "com.example.app_widgets_flutter.ACTION_REFRESH"
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_api_layout)

            // Set click listener for Refresh button
            val intent = Intent(context, ApiWidgetProvider::class.java).apply {
                action = ACTION_REFRESH
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context, appWidgetId, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.refreshButton, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        if (intent.action == ACTION_REFRESH) {
            Log.d("ApiWidgetProvider", "Refresh button clicked")
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(
                ComponentName(context, ApiWidgetProvider::class.java)
            )

            // Update TextView with new data
            for (appWidgetId in appWidgetIds) {
               val views = RemoteViews(context.packageName, R.layout.widget_api_layout)

                views.setTextViewText(R.id.widgetValue, "Refreshed at ${System.currentTimeMillis()}")
                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }
}
