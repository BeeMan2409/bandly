import { reg } from "./Rest.js";
import { log } from "./Rest.js";

// 1. Находим все элементы на странице по их ID
const loginForm = document.getElementById('loginForm');
const registerForm = document.getElementById('registerForm');
const showRegisterLink = document.getElementById('showRegister');
const showLoginLink = document.getElementById('showLogin');

const loginBtn = document.getElementById('loginBtn');
const registerBtn = document.getElementById('registerBtn');

// 2. Переключение между формами
showRegisterLink.addEventListener('click', () => {
    loginForm.classList.add('hidden');     // Скрываем логин
    registerForm.classList.remove('hidden'); // Показываем регистрацию
});

showLoginLink.addEventListener('click', () => {
    registerForm.classList.add('hidden');
    loginForm.classList.remove('hidden');
});

// 3. Обработка кнопки "Войти"
loginBtn.addEventListener('click', () => {
    // Получаем значения из полей
    const login = document.getElementById('loginLogin').value;
    const password = document.getElementById('loginPassword').value;

    if (!login || !password) {
        alert("Пожалуйста, заполните все поля!");
        return;
    }

    console.log("Попытка входа:", login, password);
    const response = log(login, password);
    localStorage.setItem('isLoggedIn', 'true');
    console.log('Успех');
    window.location.href = 'main.html';
});

// 4. Обработка кнопки "Зарегистрироваться"
registerBtn.addEventListener('click', () => {
    const name = document.getElementById('regName').value;
    const password = document.getElementById('regPassword').value;

    if (!name || !password) {
        alert("Заполните все поля для регистрации!");
        return;
    }

    if (password.length < 8) {
        alert("Пароль должен содержать минимум 8 символов");
        return;
    }

    if (name.length > 32) {
        alert("Логин не должен содержать более 32 символов")
        return;
    }

    console.log("Регистрация нового пользователя:", { name, password });
    const response = reg(name, password);
    console.log("Успех регистрации");
    window.location.href = 'main.html';
    localStorage.setItem('isLoggedIn', 'true');
    
    // Возвращаем пользователя на форму входа
    registerForm.classList.add('hidden');
    loginForm.classList.remove('hidden');
});