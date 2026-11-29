export async function reg(name, password) {
    const userData = {
        name: name,
        password: password
    };
    try {
        const response = await fetch('http://localhost:8080/users/registration', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(userData)
        });
        return await response.json();
        console.log("Успех:", result); 
    } catch (error) {
        console.log("Ошибка регистрации:", error);
    }
}

export async function log(name, password) {
    const userData = {
        name: name,
        password: password
    };
    try {
        const response = await fetch('http://localhost:8080/users/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(userData)
        });

        if (!response.ok) { // <-- Если статус 401, 403, 500 и т.д.
            throw new Error("Неверный логин или пароль"); // <-- Выбрасываем понятную ошибку
        }

        return await response.json();
        console.log("Успех:", result); 
    } catch (error) {
        console.log("Ошибка регистрации:", error);
    }
}