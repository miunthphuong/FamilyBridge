import 'package:flutter/foundation.dart';
import 'package:familybridge_mobile/services/api_service.dart';

class AuthProvider extends ChangeNotifier {
  AuthToken? _authToken;

  AuthToken? get authToken => _authToken;

  bool get isAuthenticated => _authToken != null;

  String get userName => _authToken?.name ?? 'FamilyBridge';

  Future<void> login(String email, String password) async {
    _authToken = await ApiService.login(email, password);
    notifyListeners();
  }

  void logout() {
    _authToken = null;
    notifyListeners();
  }
}
