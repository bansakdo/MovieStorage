import { Navbar, Container, Button, Nav, NavDropdown } from 'react-bootstrap';
import { Link, useNavigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import api from '../api/client';

const languages = [
  { code: 'ko', label: '한국어' },
  { code: 'en', label: 'English' },
  { code: 'ja', label: '日本語' },
];

export default function NavBar({ user, setUser }) {
  const navigate = useNavigate();
  const { t, i18n } = useTranslation();
  const isAdmin = user?.role === 'ADMIN';

  const handleLogout = async () => {
    try {
      await api.post('/auth/logout');
      setUser(null);
      navigate('/');
    } catch (e) {
      console.error('logout failed', e);
    }
  };

  const handleLanguageChange = (lng) => {
    i18n.changeLanguage(lng);
  };

  const currentLang = languages.find((l) => l.code === i18n.language) || languages[0];

  return (
    <Navbar bg="light" expand="lg" className="static-top">
      <Container>
        <Navbar.Brand as={Link} to="/">Movie Storage</Navbar.Brand>
        <Navbar.Toggle aria-controls="main-nav" />
        <Navbar.Collapse id="main-nav">
          <Nav className="me-auto">
            <Nav.Link as={Link} to="/browse">{t('nav.browse')}</Nav.Link>
            <Nav.Link as={Link} to="/videos">{t('nav.videoList')}</Nav.Link>
            {isAdmin && <Nav.Link as={Link} to="/users">{t('nav.userList')}</Nav.Link>}
          </Nav>
          <div className="d-flex align-items-center gap-2">
            <NavDropdown title={`🌐 ${currentLang.label}`} id="lang-dropdown" align="end">
              {languages.map((lang) => (
                <NavDropdown.Item
                  key={lang.code}
                  active={i18n.language === lang.code}
                  onClick={() => handleLanguageChange(lang.code)}
                >
                  {lang.label}
                </NavDropdown.Item>
              ))}
            </NavDropdown>
            {user ? (
              <>
                <span className="me-1">{t('nav.greeting', { name: user.username })}</span>
                <Button variant="outline-primary" size="sm" onClick={handleLogout}>{t('label.logout')}</Button>
              </>
            ) : (
              <Button as={Link} to="/login" variant="primary" size="sm">{t('label.login')}</Button>
            )}
          </div>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
}
