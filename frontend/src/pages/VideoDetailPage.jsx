import { useEffect, useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Container, Row, Col, Badge, Spinner, Card, Image } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import api from '../api/client';
import { getVideoById } from '../data/sampleData';
import { formatScore, normalizeScore } from '../utils/score';

export default function VideoDetailPage() {
  const { id } = useParams();
  const [video, setVideo] = useState(null);
  const [loading, setLoading] = useState(true);
  const [useSample, setUseSample] = useState(false);
  const { t } = useTranslation();

  useEffect(() => {
    setLoading(true);
    setUseSample(false);
    setVideo(null);

    api.get(`/videos/${id}`)
      .then((res) => setVideo(res.data))
      .catch((error) => {
        if (!error.response) {
          const sample = getVideoById(id);
          if (sample) {
            setVideo(sample);
            setUseSample(true);
          }
        }
      })
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" />
      </Container>
    );
  }

  if (!video) {
    return (
      <Container className="text-center mt-5">
        <h2>{t('detail.notFound')}</h2>
        <Link to="/videos" className="btn btn-primary mt-3">{t('detail.backToList')}</Link>
      </Container>
    );
  }

  const mediaType = typeof video.mediaType === 'string' ? video.mediaType : video.mediaType?.videoType;
  const isMovie = mediaType === 'MOVIE';
  const castActors = Array.isArray(video.castActors) ? video.castActors : [];
  const displayScore = formatScore(video.score);

  const genderLabel = (gender) => {
    const value = typeof gender === 'string' ? gender : gender?.gender;
    switch (value) {
      case 'M':
      case 'MALE': return t('gender.male');
      case 'F':
      case 'FEMALE': return t('gender.female');
      case 'N':
      case 'NON_BINARY': return t('gender.nonBinary');
      default: return null;
    }
  };

  return (
    <>
      {/* 히어로 섹션 */}
      <div
        style={{
          background: 'linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%)',
          color: 'white',
          padding: '3rem 0',
        }}
      >
        <Container>
          {useSample && (
            <Badge bg="warning" text="dark" className="mb-3">
              {t('detail.sampleData')}
            </Badge>
          )}
          <Row>
            <Col md={4} lg={3} className="text-center mb-4 mb-md-0">
              <img
                src={video.posterUrl || `https://via.placeholder.com/300x450/1a1a2e/e94560?text=${encodeURIComponent(video.title)}`}
                alt={video.title}
                className="rounded shadow"
                style={{ maxWidth: '100%', height: 'auto', maxHeight: '450px' }}
              />
            </Col>
            <Col md={8} lg={9}>
              <div className="d-flex align-items-center gap-2 mb-2">
                <Badge bg={isMovie ? 'danger' : 'info'} style={{ fontSize: '0.85rem' }}>
                  {isMovie ? t('media.movie') : t('media.tv')}
                </Badge>
                {video.ageRatings && (
                  <Badge bg="secondary" style={{ fontSize: '0.85rem' }}>
                    {video.ageRatings}
                  </Badge>
                )}
              </div>

              <h1 className="fw-bold mb-1">{video.title}</h1>

              <div className="d-flex align-items-center gap-3 mb-3 text-white-50" style={{ fontSize: '0.95rem' }}>
                {video.releaseYear && <span>{video.releaseYear}</span>}
                {video.runtime && <span>· {video.runtime}</span>}
                {video.directors && <span>· {t('table.director')}: {video.directors}</span>}
              </div>

              {normalizeScore(video.score) > 0 && (
                <div className="mb-3">
                  <span style={{ fontSize: '1.5rem', color: '#ffc107' }}>★</span>
                  <span className="ms-1 fw-bold" style={{ fontSize: '1.3rem' }}>{displayScore}</span>
                  <span className="text-white-50 ms-1">/ 10</span>
                </div>
              )}

              {video.genre && (
                <div className="mb-3">
                  {video.genre.split(', ').map((g) => (
                    <Badge key={g} bg="outline-light" className="me-2 border" style={{ fontSize: '0.8rem' }}>
                      {g}
                    </Badge>
                  ))}
                </div>
              )}

              {video.summary && (
                <p className="lead mb-3" style={{ fontSize: '1.05rem', color: '#a8dadc' }}>
                  {video.summary}
                </p>
              )}

              {video.overview && (
                <div>
                  <h5 className="fw-bold mb-2">{t('detail.overview')}</h5>
                  <p style={{ lineHeight: '1.8', color: '#e0e0e0' }}>{video.overview}</p>
                </div>
              )}
            </Col>
          </Row>
        </Container>
      </div>

      {castActors.length > 0 && (
        <Container className="mt-5 mb-5">
          <h3 className="fw-bold mb-4">
            <span style={{ borderBottom: '3px solid #e94560', paddingBottom: '5px' }}>{t('detail.cast')}</span>
          </h3>
          <Row xs={2} md={3} lg={5} className="g-4">
            {castActors.map((actor) => {
              const actorGenderLabel = genderLabel(actor.gender);
              return (
                <Col key={actor.id}>
                  <Card className="text-center h-100 shadow-sm border-0">
                    <Card.Body>
                      <Image
                        src={actor.profile || `https://via.placeholder.com/120x120/16213e/e94560?text=${encodeURIComponent(actor.name)}`}
                        alt={actor.name}
                        roundedCircle
                        style={{ width: '100px', height: '100px', objectFit: 'cover' }}
                        className="mb-3 shadow-sm"
                      />
                      <Card.Title style={{ fontSize: '0.95rem' }} className="fw-bold mb-1">
                        {actor.name}
                      </Card.Title>
                      {actor.role && (
                        <Card.Text className="text-muted" style={{ fontSize: '0.8rem' }}>
                          {actor.role} {t('detail.role')}
                        </Card.Text>
                      )}
                      {actorGenderLabel && (
                        <Badge bg="light" text="dark" style={{ fontSize: '0.7rem' }}>
                          {actorGenderLabel}
                        </Badge>
                      )}
                    </Card.Body>
                  </Card>
                </Col>
              );
            })}
          </Row>
        </Container>
      )}

      <Container className="mb-5">
        <h3 className="fw-bold mb-4">
          <span style={{ borderBottom: '3px solid #0f3460', paddingBottom: '5px' }}>{t('detail.info')}</span>
        </h3>
        <Card className="shadow-sm border-0">
          <Card.Body>
            <Row>
              <Col md={6}>
                <table className="table table-borderless mb-0">
                  <tbody>
                    <tr>
                      <th className="text-muted" style={{ width: '120px' }}>{t('table.title')}</th>
                      <td>{video.title}</td>
                    </tr>
                    <tr>
                      <th className="text-muted">{t('table.director')}</th>
                      <td>{video.directors || '-'}</td>
                    </tr>
                    <tr>
                      <th className="text-muted">{t('table.type')}</th>
                      <td>{isMovie ? t('media.movie') : t('media.tv')}</td>
                    </tr>
                  </tbody>
                </table>
              </Col>
              <Col md={6}>
                <table className="table table-borderless mb-0">
                  <tbody>
                    <tr>
                      <th className="text-muted" style={{ width: '120px' }}>{t('detail.releaseYear')}</th>
                      <td>{video.releaseYear || '-'}</td>
                    </tr>
                    <tr>
                      <th className="text-muted">{t('detail.runtime')}</th>
                      <td>{video.runtime || '-'}</td>
                    </tr>
                    <tr>
                      <th className="text-muted">{t('table.ageRating')}</th>
                      <td>{video.ageRatings || '-'}</td>
                    </tr>
                  </tbody>
                </table>
              </Col>
            </Row>
          </Card.Body>
        </Card>
      </Container>

      <Container className="mb-5 text-center">
        <Link to="/browse" className="btn btn-outline-primary me-2">{t('detail.backToList')}</Link>
        <Link to="/" className="btn btn-outline-secondary">{t('detail.backToHome')}</Link>
      </Container>
    </>
  );
}
