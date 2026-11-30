export async function create(ownerId, type, name) {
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
                   console.log("Успех:", result);
               } catch (error) {
                   console.log("Ошибка создания профиля :", error);
               }
}

export async function delete(userId, profileId) {
   const userData = {
           owner: ownerId,
           profileType: type,
           name: name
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
                       throw new Error("Ошибка создания профиля"); // <-- Выбрасываем понятную ошибку
                   }

                   return await response.json();
                   console.log("Успех:", result);
               } catch (error) {
                   console.log("Ошибка создания профиля :", error);
               }
}