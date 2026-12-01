import { Outlet, Link } from 'react-router-dom';

export default function Layout() {
  return (
    <div>
      <header style={{ display: 'flex', gap: '20px', padding: '15px', background: '#d6001c', color: 'white' }}>
        <h2>Bandly</h2>
        {/* Вот правильный способ навигации в React */}
        <Link to="/" style={{ color: 'white' }}>Главная</Link>
        <Link to="/login" style={{ color: 'white' }}>Войти</Link>
        <Link to="/profile" style={{ color: 'white' }}>Профиль</Link>
      </header>
      <main style={{ padding: '20px' }}>
        <Outlet />
      </main>
    </div>
  );
}