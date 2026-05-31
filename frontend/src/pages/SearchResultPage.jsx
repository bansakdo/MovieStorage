import { useEffect, useState } from 'react';
import { useSearchParams, useNavigate } from 'react-router-dom';
import { Container, Row, Col, Form, Button, Table, Spinner } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import api from '../api/client';
import { formatScore } from '../utils/score';

export default function SearchResultPage() {
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();
  const { t } = useTranslation();

  const initialKeyword = searchParams.get('keyword') || '';
  const initialType = searchParams.get('searchType') || 'all';

  const [keyword, setKeyword] = useState(initialKeyword);
  const [searchType, setSearchType] = useState(initialType);
  const [videos, setVideos] = useState([]);
  const [loading, setLoading] = useState(!!initialKeyword);

  useEffect(() => {
    if (initialKeyword) {
      let cancelled = false;
      api.get('/search', { params: { keyword: initialKeyword, searchType: initialType } })
        .then((res) => { if (!cancelled) setVideos(res.data); })
        .catch((err) => console.error('search failed', err))
        .finally(() => { if (!cancelled) setLoading(false); });
      return () => { cancelled = true; };
    }
  }, [initialKeyword, initialType]);

  const fetchResults = (kw, type) => {
    setLoading(true);
    api.get('/search', { params: { keyword: kw, searchType: type } })
      .then((res) => setVideos(res.data))
      .catch((err) => console.error('search failed', err))
      .finally(() => setLoading(false));
  };

  const handleSearch = (e) => {
    e.preventDefault();
    if (keyword.trim()) {
      navigate(`/search?keyword=${encodeURIComponent(keyword.trim())}&searchType=${searchType}`);
      fetchResults(keyword.trim(), searchType);
    }
  };

  const mediaTypeLabel = (type) => {
    if (!type) return '-';
    return type === 'MOVIE' || type.videoType === 'MOVIE' ? t('media.movie') : t('media.tv');
  };

  return (
    <Container className="mt-4">
      <h1 className="mb-4">{t('search.title')}</h1>

      <Form onSubmit={handleSearch} className="mb-4">
        <Row>
          <Col md={2}>
            <Form.Select value={searchType} onChange={(e) => setSearchType(e.target.value)}>
              <option value="all">{t('search.filter.all')}</option>
              <optgroup label={t('search.filter.works')}>
                <option value="video">{t('search.filter.worksAll')}</option>
                <option value="movie">{t('media.movie')}</option>
                <option value="drama">{t('media.tv')}</option>
              </optgroup>
              <option value="actor">{t('search.filter.actor')}</option>
            </Form.Select>
          </Col>
          <Col md={9}>
            <Form.Control
              type="text"
              placeholder={t('home.search.placeholder')}
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
            />
          </Col>
          <Col md={1}>
            <Button variant="primary" type="submit" className="w-100">{t('label.search')}</Button>
          </Col>
        </Row>
      </Form>

      {loading ? (
        <div className="text-center mt-5"><Spinner animation="border" /></div>
      ) : (
        <Table striped bordered hover responsive>
          <thead>
            <tr>
              <th>{t('table.id')}</th>
              <th>{t('table.title')}</th>
              <th>{t('table.director')}</th>
              <th>{t('table.summary')}</th>
              <th>{t('table.ageRating')}</th>
              <th>{t('table.score')}</th>
              <th>{t('table.type')}</th>
              <th>{t('table.cast')}</th>
            </tr>
          </thead>
          <tbody>
            {videos.map((video) => (
              <tr key={video.id}>
                <td>{video.id}</td>
                <td>{video.title}</td>
                <td>{video.directors}</td>
                <td>{video.summary}</td>
                <td>{video.ageRatings}</td>
                <td>{formatScore(video.score)}</td>
                <td>{mediaTypeLabel(video.mediaType)}</td>
                <td>
                  {video.castActors?.map((actor, idx) => (
                    <span key={actor.id}>
                      {actor.name}{idx < video.castActors.length - 1 ? ', ' : ''}
                    </span>
                  ))}
                </td>
              </tr>
            ))}
            {videos.length === 0 && (
              <tr><td colSpan={8} className="text-center">{t('search.empty')}</td></tr>
            )}
          </tbody>
        </Table>
      )}
    </Container>
  );
}
