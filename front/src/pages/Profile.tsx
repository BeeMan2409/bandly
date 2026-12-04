import {getByID} from "../Rest/RestProfiles.ts";
import { useState, useEffect } from 'react';

export default function Profile() {
  const [user, setUser] = useState<any[]>([]);
  
    useEffect(() => {
      const fetchProfiles = async () => { 
        try {
          const data = await getByID(localStorage.getItem('userID') || ''); 
          setUser(data); 
        } catch (error) {
          console.error("Ошибка:", error); 
        }
      };
  
      fetchProfiles(); 
    }, []);
  return (
    <div>
      {/* Отрисовываем данные */}
        <div key={user.id}>{user.name}</div>
    </div>
  );
}