package com.example.app_widgets_flutter

import android.content.Intent
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel

class MainActivity: FlutterActivity() {
    private val CHANNEL = "com.example.app_widgets_flutter/widget"

    override fun configureFlutterEngine(flutterEngine: io.flutter.embedding.engine.FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "updateWidget") {
                val value = call.argument<String>("value") ?: "N/A"

                // 🔹 Update First Widget (MyWidgetProvider)
                val intent1 = Intent(this, MyWidgetProvider::class.java).apply {
                    action = MyWidgetProvider.ACTION_UPDATE
                    putExtra("value", value)
                }
                sendBroadcast(intent1)

                // 🔹 Update Second Widget (ApiWidgetProvider)
                val intent2 = Intent(this, ApiWidgetProvider::class.java).apply {
                    action = ApiWidgetProvider.ACTION_REFRESH   // ✅ Correct constant
                    putExtra("value", value)
                }
                sendBroadcast(intent2)

                result.success("Both widgets updated")
            } else {
                result.notImplemented()
            }
        }
    }
}
