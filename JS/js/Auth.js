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
    const email = document.getElementById('loginEmail').value;
    const password = document.getElementById('loginPassword').value;

    if (!email || !password) {
        alert("Пожалуйста, заполните все поля!");
        return;
    }

    if (password.length < 8) {
        alert("Пароль должен содержать минимум 8 символов");
        return;
    }

    // В реальном проекте здесь был бы fetch() запрос к вашему серверу на Java
    console.log("Попытка входа:", email, password);
    alert(`Добро пожаловать, ${email}!`);
});

// 4. Обработка кнопки "Зарегистрироваться"
registerBtn.addEventListener('click', () => {
    const name = document.getElementById('regName').value;
    const email = document.getElementById('regEmail').value;
    const password = document.getElementById('regPassword').value;

    if (!name || !email || !password) {
        alert("Заполните все поля для регистрации!");
        return;
    }

    console.log("Регистрация нового пользователя:", { name, email, password });
    alert(`Аккаунт для ${name} успешно создан!`);
    
    // Возвращаем пользователя на форму входа
    registerForm.classList.add('hidden');
    loginForm.classList.remove('hidden');
});