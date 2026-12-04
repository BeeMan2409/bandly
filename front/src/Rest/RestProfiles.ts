export async function getAll() {
    try{
    const response = await fetch('http://localhost:8080/profiles', {
        method:'GET'
    })
    return response.json();
    } catch (error) { 
        console.error("Не удалось загрузить данные:", error); 
        throw error; 
    }
}

export async function getByID(id: string) {
    try{
    const response = await fetch('http://localhost:8080/users/' + id, {
        method:'GET'
    })
    return response.json();
    } catch (error) { 
        console.error("Не удалось загрузить данные:", error); 
        throw error; 
    }
}

export async function create(ownerId: string, type: string, name: string) {
   const userData = {
           owner: ownerId,
           profileType: type,
           name: name
       };
       try {
           const response = await fetch('http://localhost:8080/profiles', {
               method: 'POST',
               headers: {
                   'Content-Type': 'application/json'
               },
               body: JSON.stringify(userData)
           });

           if (!response.ok) { // <-- Если статус 401, 403, 500 и т.д.
                       throw new Error("Ошибка создания профиля"); // <-- Выбрасываем понятную ошибку
                   }

                   return await response.json();
               } catch (error) {
                   console.log("Ошибка создания профиля :", error);
               }
}

export async function del(userId: string, profileId: string) {
   const userData = {
           userId: userId,
           profileId: profileId
       };
       try {
           const response = await fetch('http://localhost:8080/profiles', {
               method: 'DELETE',
               headers: {
                   'Content-Type': 'application/json'
               },
               body: JSON.stringify(userData)
           });

           if (!response.ok) { // <-- Если статус 401, 403, 500 и т.д.
                       throw new Error("Ошибка удаления профиля"); // <-- Выбрасываем понятную ошибку
                   }

                   return await response.json();
               } catch (error) {
                   console.log("Ошибка удаления профиля :", error);
               }
}