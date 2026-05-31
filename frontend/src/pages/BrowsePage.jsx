import { useEffect, useState } from 'react';
import { Container, Row, Col, ButtonGroup, Button, Spinner, Form } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import api from '../api/client';
import { sampleVideos, getVideosByType } from '../data/sampleData';
import VideoCard from '../components/VideoCard';
import { normalizeScore } from '../utils/score';

export default function BrowsePage() {
  const [videos, setVideos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [useSample, setUseSample] = useState(false);
  const [activeCategory, setActiveCategory] = useState('all');
  const [sortBy, setSortBy] = useState('score');
  const { t } = useTranslation();

  const categories = [
    { id: 'all', labelKey: 'browse.category.all' },
    { id: 'movie', labelKey: 'media.movie' },
    { id: 'tv', labelKey: 'media.tv' },
    { id: 'animation', labelKey: 'browse.category.animation' },
  ];

  useEffect(() => {
    api.get('/videos')
      .then((res) => {
        setVideos(res.data);
      })
      .catch(() => {
        setVideos(sampleVideos);
        setUseSample(true);
      })
      .finally(() => setLoading(false));
  }, []);

  const handleCategoryChange = (category) => {
    setActiveCategory(category);
    if (useSample) {
      setVideos(getVideosByType(category));
    } else {
      setLoading(true);
      api.get('/videos', { params: { type: category } })
        .then((res) => setVideos(res.data))
        .catch(() => {
          setVideos(getVideosByType(category));
          setUseSample(true);
        })
        .finally(() => setLoading(false));
    }
  };

  const sortedVideos = [...videos].sort((a, b) => {
    if (sortBy === 'score') return normalizeScore(b.score) - normalizeScore(a.score);
    if (sortBy === 'title') return (a.title || '').localeCompare(b.title || '');
    if (sortBy === 'year') return (b.releaseYear || 0) - (a.releaseYear || 0);
    return 0;
  });

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" />
      </Container>
    );
  }

  return (
    <Container className="mt-4 mb-5">
      <div className="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
        <h2 className="fw-bold mb-0">
          {'🎬 '}{t('browse.title')}
          {useSample && <small className="text-warning ms-2" style={{ fontSize: '0.6em' }}>{t('browse.sampleData')}</small>}
        </h2>
        <Form.Select
          style={{ width: 'auto' }}
          value={sortBy}
          onChange={(e) => setSortBy(e.target.value)}
        >
          <option value="score">{t('browse.sort.score')}</option>
          <option value="title">{t('browse.sort.title')}</option>
          <option value="year">{t('browse.sort.year')}</option>
        </Form.Select>
      </div>

      {/* 카테고리 필터 */}
      <ButtonGroup className="mb-4">
        {categories.map((cat) => (
          <Button
            key={cat.id}
            variant={activeCategory === cat.id ? 'primary' : 'outline-primary'}
            onClick={() => handleCategoryChange(cat.id)}
          >
            {t(cat.labelKey)}
          </Button>
        ))}
      </ButtonGroup>

      {/* 카드 그리드 */}
      <Row xs={1} sm={2} md={3} lg={4} className="g-4">
        {sortedVideos.map((video) => (
          <Col key={video.id}>
            <VideoCard video={video} />
          </Col>
        ))}
      </Row>

      {sortedVideos.length === 0 && (
        <div className="text-center mt-5 text-muted">
          <h4>{t('browse.empty')}</h4>
          <p>{t('browse.emptyHint')}</p>
        </div>
      )}
    </Container>
  );
}
