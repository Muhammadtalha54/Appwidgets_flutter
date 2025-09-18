import 'package:app_widgets_flutter/servicesdart/widgetprovider.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

class HomeScreen extends StatefulWidget {
  @override
  _HomeScreenState createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  static const platform = MethodChannel(
    'com.example.app_widgets_flutter/widget',
  );
  int counter = 0;

  Future<void> updateWidget(String value) async {
    try {
      await platform.invokeMethod('updateWidget', {"value": value});
    } catch (e) {
      print("Error updating widget: $e");
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("App with Widget")),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text("Counter: $counter", style: TextStyle(fontSize: 24)),
            ElevatedButton(
              onPressed: () {
                setState(() {
                  counter++;
                });
                updateWidget(counter.toString());
              },
              child: Text("Increase Counter"),
            ),
            ElevatedButton(
              onPressed: () async {
                await WidgetUpdater.updateWidgetFromApi();
              },
              child: Text("Update Widget"),
            ),
          ],
        ),
      ),
    );
  }
}
