'use client';

import useSWR from 'swr';
import { fetcher } from '../lib/api';

interface MediaItem {
  id: string;
  url: string;
  thumbnailUrl?: string;
  caption?: string;
  uploadedAt: string;
  type: string;
}

export default function FamilyFeed() {
  const { data, error } = useSWR<MediaItem[]>('/api/media/recent', fetcher, {
    refreshInterval: 15000,
  });

  if (error) {
    return <p className="error">Không thể tải feed hiện tại.</p>;
  }

  if (!data) {
    return <p>Đang tải...</p>;
  }

  return (
    <div className="feed-grid">
      {data.map((item) => (
        <article key={item.id} className="feed-card">
          <img src={item.thumbnailUrl || item.url} alt={item.caption || 'Family media'} />
          <div className="feed-card-body">
            <p>{item.caption || 'Khoảnh khắc gia đình mới nhất'}</p>
            <small>{new Date(item.uploadedAt).toLocaleString()}</small>
          </div>
        </article>
      ))}
    </div>
  );
}
