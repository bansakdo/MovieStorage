import { StrictMode, Suspense } from 'react'
import { createRoot } from 'react-dom/client'
import App from './App.jsx'
import './i18n'

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <Suspense fallback={<div className="text-center mt-5">Loading...</div>}>
      <App />
    </Suspense>
  </StrictMode>,
)
