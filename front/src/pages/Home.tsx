export default function Home() {
  return (
    <div>
      <h1>Поиск работы</h1>
      <div style={{ padding: '30px', background: '#f0f0f0', borderRadius: '8px' }}>
        <input type="text" placeholder="Иструмент, жанр или имя" style={{ width: '300px', padding: '10px' }} />
        <button style={{ padding: '10px 20px', background: '#d6001c', color: 'white', border: 'none', marginLeft: '10px' }}>Найти</button>
      </div>
      <p>Здесь будет список анкет</p>
    </div>
  );
}