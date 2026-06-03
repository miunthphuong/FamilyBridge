import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:familybridge_mobile/providers/auth_provider.dart';
import 'package:familybridge_mobile/widgets/media_card.dart';
import 'package:familybridge_mobile/services/api_service.dart';
import 'package:familybridge_mobile/screens/media_detail_screen.dart';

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
    setState(() {
      _loading = true;
    });

    try {
      final authToken = context.read<AuthProvider>().authToken?.token;
      final items = await ApiService.fetchRecentMedia(authToken: authToken);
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

  void _logout() {
    context.read<AuthProvider>().logout();
  }

  @override
  Widget build(BuildContext context) {
    final authProvider = context.watch<AuthProvider>();
    final userName = authProvider.userName;

    return Scaffold(
      appBar: AppBar(
        title: Text('Chào, $userName'),
        actions: [
          IconButton(
            icon: const Icon(Icons.logout),
            onPressed: _logout,
            tooltip: 'Đăng xuất',
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: _loading
            ? const Center(child: CircularProgressIndicator())
            : _error != null
                ? Center(child: Text(_error!))
                : _mediaItems.isEmpty
                    ? const Center(
                        child: Text(
                          'Không có kỷ niệm nào để hiển thị. Hãy kiểm tra lại sau.',
                          textAlign: TextAlign.center,
                        ),
                      )
                    : ListView.separated(
                        itemCount: _mediaItems.length,
                        separatorBuilder: (_, __) => const SizedBox(height: 12),
                        itemBuilder: (context, index) {
                          final item = _mediaItems[index];
                          return InkWell(
                            onTap: () {
                              Navigator.of(context).push(
                                MaterialPageRoute(
                                  builder: (_) => MediaDetailScreen(item: item),
                                ),
                              );
                            },
                            child: MediaCard(item: item),
                          );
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
