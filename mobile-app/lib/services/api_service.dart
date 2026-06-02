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

  MediaItem({
    required this.id,
    required this.url,
    this.thumbnailUrl,
    this.caption,
    required this.uploadedAt,
    required this.type,
  });

  factory MediaItem.fromJson(Map<String, dynamic> json) {
    return MediaItem(
      id: json['id'] as String,
      url: json['url'] as String,
      thumbnailUrl: json['thumbnailUrl'] as String?,
      caption: json['caption'] as String?,
      uploadedAt: json['uploadedAt'] as String,
      type: json['type'] as String,
    );
  }
}

class ApiService {
  static Future<List<MediaItem>> fetchRecentMedia() async {
    final uri = Uri.parse('$_baseUrl/media/recent');
    final response = await http.get(uri);

    if (response.statusCode != 200) {
      throw Exception('Failed to load media');
    }

    final data = jsonDecode(response.body) as List<dynamic>;
    return data.map((item) => MediaItem.fromJson(item as Map<String, dynamic>)).toList();
  }
}
