var students = [];
var authToken = null;

var loginScreen = document.getElementById("loginScreen");
var adminScreen = document.getElementById("adminScreen");
var teacherScreen = document.getElementById("teacherScreen");

var loginForm = document.getElementById("loginForm");
var loginBtn = document.getElementById("loginBtn");
var emailInput = document.getElementById("emailInput");
var passwordInput = document.getElementById("passwordInput");
var loginError = document.getElementById("loginError");

function showScreen(screen) {
  loginScreen.classList.remove("active");
  adminScreen.classList.remove("active");
  teacherScreen.classList.remove("active");

  screen.classList.add("active");
}

function showLoginError(message) {
  loginError.textContent = message;
  loginError.classList.remove("hidden");
}

// Вход через backend
loginForm.addEventListener("submit", async function (event) {
  event.preventDefault();

  var email = emailInput.value.trim();
  var password = passwordInput.value;

  loginError.classList.add("hidden");
  loginError.textContent = "";

  if (!email || !password) {
    showLoginError("Введите email и пароль.");
    return;
  }

  authToken = null;
  loginBtn.disabled = true;
  loginBtn.textContent = "Входим...";

  try {
    var response = await fetch("/api/v1/auth/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        email: email,
        password: password
      })
    });

    if (!response.ok) {
      if (response.status === 401 || response.status === 403) {
        throw new Error("Неверный email или пароль, либо вход запрещён.");
      }

      throw new Error("Ошибка сервера: " + response.status);
    }

    var data = await response.json();

    if (
        typeof data.token !== "string" ||
        !data.token ||
        !Array.isArray(data.roles)
    ) {
      throw new Error("Сервер вернул некорректный ответ.");
    }

    var isAdmin =
        data.roles.includes("ROLE_ADMIN") ||
        data.roles.includes("ROLE_SUPER_ADMIN");

    var isTeacher = data.roles.includes("ROLE_TEACHER");

    if (!isAdmin && !isTeacher) {
      throw new Error("У вашей учётной записи нет доступа.");
    }

    authToken = data.token;
    passwordInput.value = "";

    if (isAdmin) {
      document.getElementById("adminNameInput").value = "";
      document.getElementById("adminSearchInput").value = "";
      document.getElementById("adminSearchResult").textContent = "";

      renderAdminList();
      showScreen(adminScreen);
    } else {
      document.getElementById("searchInput").value = "";
      document.getElementById("searchResult").textContent = "";

      showScreen(teacherScreen);
    }
  } catch (error) {
    authToken = null;

    if (error instanceof TypeError) {
      showLoginError("Нет соединения с сервером. Проверьте запуск backend.");
    } else {
      showLoginError(error.message || "Ошибка входа.");
    }
  } finally {
    loginBtn.disabled = false;
    loginBtn.textContent = "Войти";
  }
});

// Добавление студента в локальный список
document.getElementById("addStudentBtn").onclick = function () {
  var input = document.getElementById("adminNameInput");
  var name = input.value.trim();

  if (name === "") return;

  students.push(name);
  input.value = "";

  renderAdminList();
};

// Удаление студента из локального списка
document.getElementById("deleteStudentBtn").onclick = function () {
  var input = document.getElementById("adminNameInput");
  var name = input.value.trim();

  if (name === "") return;

  students = students.filter(function (student) {
    return student.toLowerCase() !== name.toLowerCase();
  });

  input.value = "";

  renderAdminList();
};

// Отображение списка
function renderAdminList() {
  var box = document.getElementById("adminAllStudents");

  box.textContent = students.length === 0
      ? "Список пуст"
      : students.join("\n");
}

// Общая функция поиска
function searchStudents(inputId, resultId) {
  var query = document.getElementById(inputId)
      .value.trim().toLowerCase();

  var box = document.getElementById(resultId);

  if (query === "") {
    box.textContent = "Введите имя для поиска";
    return;
  }

  var found = students.filter(function (student) {
    return student.toLowerCase().includes(query);
  });

  box.textContent = found.length > 0
      ? found.join("\n")
      : "Ничего не найдено";
}

// Поиск администратора
document.getElementById("adminSearchBtn").onclick = function () {
  searchStudents("adminSearchInput", "adminSearchResult");
};

// Поиск учителя
document.getElementById("searchBtn").onclick = function () {
  searchStudents("searchInput", "searchResult");
};
