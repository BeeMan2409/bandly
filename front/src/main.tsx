import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx' // <-- Импортируем именно App

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <App /> {/* <-- Рендерим App, а не Login */}
  </StrictMode>,
)