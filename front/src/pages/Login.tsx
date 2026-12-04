import { useState } from 'react';
import { useNavigate } from 'react-router-dom'; // <-- Импортируем хук для навигации

export default function Login() {
  const [name, setName] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  
  const navigate = useNavigate(); // <-- Создаем функцию для перехода

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    setMessage('Отправка...');

    try {
      const response = await fetch('http://localhost:8080/users/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ name, password })
      });

      if (!response.ok) {
        throw new Error('Неверный логин или пароль');
      }

      const data = await response.json();
      // Если успех:
      localStorage.setItem('userID', data.id);
      
      // ПЕРЕХОД НА ГЛАВНУЮ (или на профиль)
      navigate('/'); // <-- Переходим на главную страницу (Home.tsx)
      
    } catch (error: any) {
      setMessage(error.message);
    }
  };

  return (
    <div style={{ maxWidth: '400px', margin: '0 auto' }}>
      <h1>Вход в систему</h1>
      <form onSubmit={handleLogin} style={{ display: 'flex', flexDirection: 'column', gap: '10px' }}>
        <input 
          type="text" 
          placeholder="Логин" 
          value={name} 
          onChange={(e) => setName(e.target.value)} 
          style={{ padding: '10px' }}
        />
        <input 
          type="password" 
          placeholder="Пароль" 
          value={password} 
          onChange={(e) => setPassword(e.target.value)} 
          style={{ padding: '10px' }}
        />
        <button type="submit" style={{ padding: '10px', background: '#d6001c', color: 'white', border: 'none' }}>
          Войти
        </button>
      </form>
      <p style={{ color: 'red' }}>{message}</p>
    </div>
  );
}