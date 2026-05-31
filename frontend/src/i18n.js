import i18n from 'i18next';
import { initReactI18next } from 'react-i18next';
import api from './api/client';

/**
 * i18next 커스텀 백엔드 — DB에서 다국어 메시지를 가져온다.
 * GET /api/messages?locale={lng} → { "code": "content", ... }
 */
const ApiBackend = {
  type: 'backend',
  init() {},
  read(language, _namespace, callback) {
    api
      .get('/messages', { params: { locale: language } })
      .then((res) => callback(null, res.data))
      .catch((err) => {
        console.warn(`[i18n] ${language} 번역 로드 실패, fallback 사용`, err);
        callback(null, {});
      });
  },
};

/**
 * 브라우저 언어 감지 → 지원 언어에 포함되면 해당 언어, 아니면 'ko'
 */
const supportedLngs = ['ko', 'en', 'ja'];

function detectLanguage() {
  const stored = localStorage.getItem('i18nextLng');
  if (stored && supportedLngs.includes(stored)) return stored;

  const browserLang = navigator.language?.split('-')[0];
  if (browserLang && supportedLngs.includes(browserLang)) return browserLang;

  return 'ko';
}

i18n
  .use(ApiBackend)
  .use(initReactI18next)
  .init({
    lng: detectLanguage(),
    fallbackLng: 'ko',
    supportedLngs,
    ns: ['translation'],
    defaultNS: 'translation',
    interpolation: {
      escapeValue: false, // React는 기본적으로 XSS 방지
    },
    react: {
      useSuspense: true,
    },
  });

// 언어 변경 시 localStorage에 저장
i18n.on('languageChanged', (lng) => {
  localStorage.setItem('i18nextLng', lng);
});

export default i18n;

