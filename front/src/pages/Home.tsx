import {getAll} from "../Rest/RestProfiles.ts";
import { useState, useEffect } from 'react';

export default function Home() {
  const [profiles, setProfiles] = useState<any[]>([]);

  useEffect(() => {
    const fetchProfiles = async () => { 
      try {
        const data = await getAll(); 
        setProfiles(data); 
      } catch (error) {
        console.error("Ошибка:", error); 
      }
    };

    fetchProfiles(); 
  }, []); 
  return (
    <div>
      <h1>Поиск работы</h1>
      <div style={{ padding: '30px', background: '#f0f0f0', borderRadius: '8px' }}>
        <input type="text" placeholder="Иструмент, жанр или имя" style={{ width: '300px', padding: '10px' }} />
        <button style={{ padding: '10px 20px', background: '#d6001c', color: 'white', border: 'none', marginLeft: '10px' }}>Найти</button>
      </div>
      <h2>Анкеты</h2>
      {/* Отрисовываем данные */}
      {profiles.map((profile) => (
        <div key={profile.id}>{profile.name}</div>
      ))}
    </div>
  );
}