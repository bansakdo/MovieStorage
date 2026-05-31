import { useEffect, useState } from 'react';
import { Container, Table, Spinner } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import api from '../api/client';
import { formatScore } from '../utils/score';

export default function VideoListPage() {
  const [videos, setVideos] = useState([]);
  const [loading, setLoading] = useState(true);
  const { t } = useTranslation();

  useEffect(() => {
    api.get('/videos')
      .then((res) => setVideos(res.data))
      .catch((err) => console.error('video list fetch failed', err))
      .finally(() => setLoading(false));
  }, []);

  const mediaTypeLabel = (type) => {
    if (!type) return '-';
    return type === 'MOVIE' || type.videoType === 'MOVIE' ? t('media.movie') : t('media.tv');
  };

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" />
      </Container>
    );
  }

  return (
    <Container className="mt-4">
      <h1 className="mb-4">{t('videoList.title')}</h1>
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
              <td>
                {video.summary && video.summary.length >= 100
                  ? video.summary.substring(0, 97) + '...'
                  : video.summary}
              </td>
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
            <tr><td colSpan={8} className="text-center">{t('videoList.empty')}</td></tr>
          )}
        </tbody>
      </Table>
    </Container>
  );
}
