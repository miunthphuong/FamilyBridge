import Link from 'next/link';
import FamilyFeed from '../components/FamilyFeed';

export default function Home() {
  return (
    <main className="page-container">
      <header className="hero">
        <h1>FamilyBridge AI</h1>
        <p>Keep grandparents connected with family stories, photos, and video moments.</p>
        <div className="hero-actions">
          <Link className="button" href="/login">Login</Link>
          <Link className="button button-secondary" href="/media">Media Feed</Link>
        </div>
      </header>

      <section className="section">
        <h2>Featured Family Feed</h2>
        <FamilyFeed />
      </section>
    </main>
  );
}
