import 'dart:convert';
import 'package:http/http.dart' as http;

const _baseUrl = 'http://10.0.2.2:8080/api';

class MediaItem {
  final String id;
  final String url;
  final String? thumbnailUrl;
  final String? caption;
  final String uploadedAt;
  final String type;
  final String? mimeType;
  final int? durationSeconds;

  MediaItem({
    required this.id,
    required this.url,
    this.thumbnailUrl,
    this.caption,
    required this.uploadedAt,
    required this.type,
    this.mimeType,
    this.durationSeconds,
  });

  factory MediaItem.fromJson(Map<String, dynamic> json) {
    return MediaItem(
      id: json['id'] as String,
      url: json['url'] as String,
      thumbnailUrl: json['thumbnailUrl'] as String?,
      caption: json['caption'] as String?,
      uploadedAt: json['uploadedAt'] as String,
      type: json['type'] as String,
      mimeType: json['mimeType'] as String?,
      durationSeconds: json['durationSeconds'] as int?,
    );
  }
}

class AuthToken {
  final String token;
  final String userId;
  final String email;
  final String name;
  final int expiresIn;

  AuthToken({
    required this.token,
    required this.userId,
    required this.email,
    required this.name,
    required this.expiresIn,
  });

  factory AuthToken.fromJson(Map<String, dynamic> json) {
    return AuthToken(
      token: json['token'] as String,
      userId: json['userId'].toString(),
      email: json['email'] as String,
      name: json['name'] as String,
      expiresIn: json['expiresIn'] as int,
    );
  }
}

class ApiService {
  static Future<List<MediaItem>> fetchRecentMedia({String? authToken}) async {
    final uri = Uri.parse('$_baseUrl/media/recent');
    final headers = <String, String>{
      'Content-Type': 'application/json',
    };

    if (authToken != null) {
      headers['Authorization'] = 'Bearer $authToken';
    }

    final response = await http.get(uri, headers: headers);

    if (response.statusCode != 200) {
      throw Exception('Failed to load media: ${response.statusCode}');
    }

    final decoded = jsonDecode(response.body);
    final List<dynamic> data;

    if (decoded is Map<String, dynamic> && decoded.containsKey('data')) {
      final rawData = decoded['data'];
      if (rawData is List<dynamic>) {
        data = rawData;
      } else {
        throw Exception('Unexpected media payload');
      }
    } else if (decoded is List<dynamic>) {
      data = decoded;
    } else {
      throw Exception('Unexpected media payload');
    }

    return data.map((item) => MediaItem.fromJson(item as Map<String, dynamic>)).toList();
  }

  static Future<AuthToken> login(String email, String password) async {
    final uri = Uri.parse('$_baseUrl/auth/login');
    final response = await http.post(
      uri,
      headers: {'Content-Type': 'application/json'},
      body: jsonEncode({'email': email, 'password': password}),
    );

    if (response.statusCode != 200) {
      throw Exception('Login failed: ${response.statusCode}');
    }

    final body = jsonDecode(response.body) as Map<String, dynamic>;
    if (body['success'] != true || body['data'] == null) {
      throw Exception(body['message'] as String? ?? 'Login failed');
    }

    final data = body['data'] as Map<String, dynamic>;
    return AuthToken.fromJson(data);
  }
}
