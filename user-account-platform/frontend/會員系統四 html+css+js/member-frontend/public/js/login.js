import { loginApi } from "./api.js";
import { saveAuth, isLoggedIn } from "./auth.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("loginForm");
const message = document.getElementById("message");

if (isLoggedIn()) {
  goTo("./me.html");
}

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const email = document.getElementById("email").value.trim();
  const password = document.getElementById("password").value.trim();

  if (!email || !password) {
    setMessage(message, "請輸入帳號與密碼", "error");
    return;
  }

  setMessage(message, "登入中...");

  try {
    const data = await loginApi({
      email,
      password
    });

    console.log("login response =", data);

    saveAuth(data);

    console.log("saved token =", localStorage.getItem("accessToken"));
    console.log("saved role =", localStorage.getItem("role"));
    console.log("saved email =", localStorage.getItem("email"));

    setMessage(message, "登入成功", "success");
    goTo("./me.html");
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});