import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Layout from './Layout';
import Home from './pages/Home';
import Login from './pages/Login';
import Profile from './pages/Profile';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Все страницы внутри Layout (с общей шапкой) */}
        <Route path="/" element={<Layout />}>
          <Route index element={<Home />} /> {/* Главная */}
          <Route path="login" element={<Login />} /> {/* Вход */}
          <Route path="profile" element={<Profile />} /> {/* Профиль */}
        </Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App;