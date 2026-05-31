import { useEffect, useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { Container, Row, Col, Form, Button, Spinner } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import { sampleVideos } from '../data/sampleData';
import VideoCard from '../components/VideoCard';
import api from '../api/client';

export default function HomePage() {
  const [keyword, setKeyword] = useState('');
  const [trending, setTrending] = useState([]);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();
  const { t } = useTranslation();

  useEffect(() => {
    api.get('/videos/featured')
      .then((res) => setTrending(res.data.slice(0, 4)))
      .catch(() => {
        const fallback = [...sampleVideos].sort((a, b) => b.score - a.score).slice(0, 4);
        setTrending(fallback);
      })
      .finally(() => setLoading(false));
  }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    if (keyword.trim()) {
      navigate(`/search?keyword=${encodeURIComponent(keyword.trim())}`);
    }
  };

  return (
    <>
      {/* 히어로 섹션 */}
      <header
        style={{
          background: 'linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%)',
          color: 'white',
          padding: '4rem 0',
        }}
      >
        <Container className="position-relative">
          <Row className="justify-content-center">
            <Col xl={7} className="text-center">
              <h1 className="fw-bold mb-3" style={{ fontSize: '2.5rem' }}>
                {'🎬 '}{t('home.hero.title')}
              </h1>
              <p className="lead mb-4" style={{ color: '#a8dadc' }}>
                {t('home.hero.subtitle')}
              </p>
              <Form onSubmit={handleSearch}>
                <Row className="justify-content-center">
                  <Col md={8}>
                    <Form.Control
                      type="text"
                      size="lg"
                      placeholder={t('home.search.placeholder')}
                      value={keyword}
                      onChange={(e) => setKeyword(e.target.value)}
                      style={{
                        borderRadius: '50px',
                        paddingLeft: '1.5rem',
                        border: 'none',
                        boxShadow: '0 4px 15px rgba(0,0,0,0.3)',
                      }}
                    />
                  </Col>
                  <Col xs="auto">
                    <Button
                      variant="danger"
                      size="lg"
                      type="submit"
                      style={{ borderRadius: '50px', paddingLeft: '2rem', paddingRight: '2rem' }}
                    >
                      {t('label.search')}
                    </Button>
                  </Col>
                </Row>
              </Form>
            </Col>
          </Row>
        </Container>
      </header>

      {/* 인기 콘텐츠 섹션 */}
      <Container className="mt-5 mb-5">
        <div className="d-flex justify-content-between align-items-center mb-4">
          <h3 className="fw-bold">
            {'🔥 '}{t('home.trending')}
          </h3>
          <Link to="/browse" className="btn btn-outline-primary btn-sm">
            {t('home.viewAll')}
          </Link>
        </div>
        {loading ? (
          <div className="text-center py-5"><Spinner animation="border" /></div>
        ) : (
          <Row xs={1} sm={2} md={4} className="g-4">
            {trending.map((video) => (
              <Col key={video.id}>
                <VideoCard video={video} />
              </Col>
            ))}
          </Row>
        )}
      </Container>

      {/* 카테고리 섹션 */}
      <div style={{ background: '#f8f9fa', padding: '3rem 0' }}>
        <Container>
          <h3 className="fw-bold text-center mb-4">{t('home.category.title')}</h3>
          <Row className="g-4 justify-content-center">
            {[
              { icon: '🎥', labelKey: 'home.category.movie', descKey: 'home.category.movie.desc', link: '/browse?type=movie' },
              { icon: '📺', labelKey: 'home.category.tv', descKey: 'home.category.tv.desc', link: '/browse?type=tv' },
              { icon: '🎌', labelKey: 'home.category.animation', descKey: 'home.category.animation.desc', link: '/browse?type=animation' },
            ].map((cat) => (
              <Col key={cat.labelKey} md={4}>
                <Link to={cat.link} style={{ textDecoration: 'none' }}>
                  <div
                    className="text-center p-4 rounded shadow-sm bg-white h-100"
                    style={{ transition: 'transform 0.2s' }}
                  >
                    <div style={{ fontSize: '3rem' }}>{cat.icon}</div>
                    <h5 className="fw-bold mt-2">{t(cat.labelKey)}</h5>
                    <p className="text-muted mb-0">{t(cat.descKey)}</p>
                  </div>
                </Link>
              </Col>
            ))}
          </Row>
        </Container>
      </div>
    </>
  );
}
