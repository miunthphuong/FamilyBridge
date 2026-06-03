import 'package:flutter/material.dart';
import 'package:familybridge_mobile/services/api_service.dart';

class MediaDetailScreen extends StatelessWidget {
  final MediaItem item;

  const MediaDetailScreen({super.key, required this.item});

  @override
  Widget build(BuildContext context) {
    final isVideo = item.type.toUpperCase() == 'VIDEO';

    return Scaffold(
      appBar: AppBar(
        title: Text(item.caption ?? 'Chi tiết media'),
      ),
      body: SingleChildScrollView(
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: [
            if (item.thumbnailUrl != null)
              Stack(
                children: [
                  Image.network(
                    item.thumbnailUrl!,
                    height: 280,
                    width: double.infinity,
                    fit: BoxFit.cover,
                    errorBuilder: (_, __, ___) => Container(
                      height: 280,
                      color: Colors.grey.shade200,
                      child: const Icon(Icons.broken_image, size: 56),
                    ),
                  ),
                  if (isVideo)
                    const Positioned(
                      top: 16,
                      right: 16,
                      child: CircleAvatar(
                        backgroundColor: Colors.black54,
                        child: Icon(Icons.play_arrow, color: Colors.white),
                      ),
                    ),
                ],
              )
            else
              Container(
                height: 280,
                color: Colors.grey.shade200,
                child: const Center(
                  child: Icon(Icons.image, size: 72, color: Colors.grey),
                ),
              ),
            Padding(
              padding: const EdgeInsets.all(16.0),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(
                    item.caption ?? 'Khoảnh khắc gia đình mới nhất',
                    style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold),
                  ),
                  const SizedBox(height: 12),
                  Row(
                    children: [
                      Chip(label: Text(item.type)),
                      const SizedBox(width: 8),
                      if (item.mimeType != null)
                        Chip(label: Text(item.mimeType!)),
                    ],
                  ),
                  const SizedBox(height: 16),
                  Text(
                    'Đã tải lên: ${item.uploadedAt}',
                    style: TextStyle(color: Colors.grey.shade700),
                  ),
                  const SizedBox(height: 12),
                  if (item.durationSeconds != null)
                    Text(
                      'Thời lượng: ${item.durationSeconds} giây',
                      style: TextStyle(color: Colors.grey.shade700),
                    ),
                  const SizedBox(height: 24),
                  ElevatedButton.icon(
                    onPressed: () {
                      ScaffoldMessenger.of(context).showSnackBar(
                        const SnackBar(
                          content: Text('Tính năng xem đầy đủ sẽ được hỗ trợ sau.'),
                        ),
                      );
                    },
                    icon: const Icon(Icons.open_in_new),
                    label: const Text('Mở media đầy đủ'),
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}
