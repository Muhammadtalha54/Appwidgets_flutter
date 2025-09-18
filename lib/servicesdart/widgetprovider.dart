import 'dart:convert';
import 'package:flutter/services.dart';
import 'package:http/http.dart' as http;

class WidgetUpdater {
  static const platform = MethodChannel(
    "com.example.app_widgets_flutter/widget",
  );

  // Call API + send to widget
  static Future<void> updateWidgetFromApi() async {
    try {
      final response = await http.get(
        Uri.parse("https://api.example.com/data"),
      );
      if (response.statusCode == 200) {
        final data = jsonDecode(response.body);

        // Example: assume API returns { "value": "123" }
        final value = data["value"].toString();

        await platform.invokeMethod("updateWidget", {"value": value});
      } else {
        await platform.invokeMethod("updateWidget", {
          "value": "Error: ${response.statusCode}",
        });
      }
    } catch (e) {
      await platform.invokeMethod("updateWidget", {"value": "Network Error"});
    }
  }
}
