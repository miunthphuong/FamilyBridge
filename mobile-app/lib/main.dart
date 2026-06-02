import 'package:flutter/material.dart';
import 'package:familybridge_app/screens/home_screen.dart';

void main() {
  runApp(const FamilyBridgeApp());
}

class FamilyBridgeApp extends StatelessWidget {
  const FamilyBridgeApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'FamilyBridge AI',
      theme: ThemeData(
        primarySwatch: Colors.blue,
        brightness: Brightness.light,
      ),
      home: const HomeScreen(),
    );
  }
}
