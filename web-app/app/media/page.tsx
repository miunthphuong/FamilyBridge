import FamilyFeed from '../../components/FamilyFeed';

export default function MediaPage() {
  return (
    <main className="page-container">
      <section className="section">
        <h1>Media Feed</h1>
        <p>Browse the latest family photos and memories.</p>
        <FamilyFeed />
      </section>
    </main>
  );
}
