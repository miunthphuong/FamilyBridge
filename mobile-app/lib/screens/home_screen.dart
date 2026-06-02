import 'package:flutter/material.dart';
import 'package:familybridge_app/widgets/media_card.dart';
import 'package:familybridge_app/services/api_service.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  bool _loading = true;
  String? _error;
  List<MediaItem> _mediaItems = [];

  @override
  void initState() {
    super.initState();
    _loadMedia();
  }

  Future<void> _loadMedia() async {
    try {
      final items = await ApiService.fetchRecentMedia();
      setState(() {
        _mediaItems = items;
        _error = null;
      });
    } catch (e) {
      setState(() {
        _error = 'Không thể tải dữ liệu. Vui lòng thử lại.';
      });
    } finally {
      setState(() {
        _loading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('FamilyBridge AI'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: _loading
            ? const Center(child: CircularProgressIndicator())
            : _error != null
                ? Center(child: Text(_error!))
                : ListView.separated(
                    itemCount: _mediaItems.length,
                    separatorBuilder: (_, __) => const SizedBox(height: 12),
                    itemBuilder: (context, index) {
                      return MediaCard(item: _mediaItems[index]);
                    },
                  ),
      ),
      floatingActionButton: FloatingActionButton(
        onPressed: _loadMedia,
        child: const Icon(Icons.refresh),
      ),
    );
  }
}
