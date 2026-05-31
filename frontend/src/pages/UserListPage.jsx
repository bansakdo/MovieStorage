import { useEffect, useState } from 'react';
import { Container, Table, Spinner, Alert } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';
import api from '../api/client';

export default function UserListPage() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const { t } = useTranslation();

  const genderLabel = (gender) => {
    if (!gender) return '-';
    const g = typeof gender === 'string' ? gender : gender.gender;
    switch (g) {
      case 'M':
      case 'MALE': return t('gender.male');
      case 'F':
      case 'FEMALE': return t('gender.female');
      case 'N':
      case 'NON_BINARY': return t('gender.nonBinary');
      default: return g;
    }
  };

  useEffect(() => {
    api.get('/users')
      .then((res) => setUsers(res.data))
      .catch((err) => {
        console.error('user list fetch failed', err);
        if (err.response?.status === 403) {
          setError(t('error.access.denied'));
        } else if (err.response?.status === 401) {
          setError(t('error.auth.required'));
        } else {
          setError(t('error.server.internal'));
        }
      })
      .finally(() => setLoading(false));
  }, [t]);

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" />
      </Container>
    );
  }

  return (
    <Container className="mt-4">
      <h1 className="mb-4">{t('userList.title')}</h1>
      {error && <Alert variant="danger">{error}</Alert>}
      {!error && (
        <Table striped bordered hover responsive>
          <thead>
            <tr>
              <th>{t('table.userId')}</th>
              <th>{t('table.name')}</th>
              <th>{t('table.age')}</th>
              <th>{t('table.gender')}</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user) => (
              <tr key={user.id}>
                <td>{user.username}</td>
                <td>{user.name}</td>
                <td>{user.age}</td>
                <td>{genderLabel(user.gender)}</td>
              </tr>
            ))}
            {users.length === 0 && (
              <tr><td colSpan={4} className="text-center">{t('userList.empty')}</td></tr>
            )}
          </tbody>
        </Table>
      )}
    </Container>
  );
}
