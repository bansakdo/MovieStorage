import { Card, Badge } from 'react-bootstrap';
import { Link } from 'react-router-dom';
import { formatScore, normalizeScore } from '../utils/score';

export default function VideoCard({ video }) {
  const mediaType = typeof video.mediaType === 'string' ? video.mediaType : video.mediaType?.videoType;
  const isMovie = mediaType === 'MOVIE';
  const displayScore = formatScore(video.score);

  return (
    <Card className="h-100 shadow-sm video-card" style={{ transition: 'transform 0.2s', cursor: 'pointer' }}>
      <Link to={`/videos/${video.id}`} style={{ textDecoration: 'none', color: 'inherit' }}>
        <div style={{ position: 'relative', overflow: 'hidden' }}>
          <Card.Img
            variant="top"
            src={video.posterUrl || `https://via.placeholder.com/300x450/1a1a2e/e94560?text=${encodeURIComponent(video.title)}`}
            alt={video.title}
            style={{ height: '350px', objectFit: 'cover' }}
          />
          <Badge
            bg={isMovie ? 'danger' : 'info'}
            style={{ position: 'absolute', top: '10px', right: '10px', fontSize: '0.75rem' }}
          >
            {isMovie ? '영화' : 'TV'}
          </Badge>
          {normalizeScore(video.score) > 0 && (
            <Badge
              bg="warning"
              text="dark"
              style={{ position: 'absolute', top: '10px', left: '10px', fontSize: '0.8rem' }}
            >
              ★ {displayScore}
            </Badge>
          )}
        </div>
        <Card.Body className="d-flex flex-column">
          <Card.Title className="fw-bold" style={{ fontSize: '1rem' }}>
            {video.title}
          </Card.Title>
          <Card.Text className="text-muted" style={{ fontSize: '0.85rem' }}>
            {video.directors}
            {video.releaseYear && ` · ${video.releaseYear}`}
          </Card.Text>
          <Card.Text style={{ fontSize: '0.85rem', flex: 1 }}>
            {video.summary && video.summary.length > 60
              ? video.summary.substring(0, 57) + '...'
              : video.summary}
          </Card.Text>
          {video.genre && (
            <div className="mt-auto">
              {video.genre.split(', ').map((g) => (
                <Badge key={g} bg="secondary" className="me-1" style={{ fontSize: '0.7rem' }}>
                  {g}
                </Badge>
              ))}
            </div>
          )}
        </Card.Body>
      </Link>
    </Card>
  );
}
