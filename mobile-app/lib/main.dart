import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:familybridge_mobile/providers/auth_provider.dart';
import 'package:familybridge_mobile/screens/home_screen.dart';
import 'package:familybridge_mobile/screens/login_screen.dart';

void main() {
  runApp(const FamilyBridgeApp());
}

class FamilyBridgeApp extends StatelessWidget {
  const FamilyBridgeApp({super.key});

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (_) => AuthProvider(),
      child: MaterialApp(
        title: 'FamilyBridge AI',
        theme: ThemeData(
          primarySwatch: Colors.blue,
          brightness: Brightness.light,
        ),
        home: Consumer<AuthProvider>(
          builder: (context, authProvider, _) {
            return authProvider.isAuthenticated ? const HomeScreen() : const LoginScreen();
          },
        ),
        routes: {
          '/home': (_) => const HomeScreen(),
        },
      ),
    );
  }
}
