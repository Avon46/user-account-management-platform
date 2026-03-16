import { registerApi } from "./api.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("registerForm");
const message = document.getElementById("message");

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const name = document.getElementById("name").value.trim();
  const email = document.getElementById("email").value.trim();
  const phone = document.getElementById("phone").value.trim();
  const password = document.getElementById("password").value.trim();

  if (!name || !email || !phone || !password) {
    setMessage(message, "請完整填寫所有欄位", "error");
    return;
  }

  setMessage(message, "註冊中...");

  try {
    await registerApi({
      name,
      email,
      phone,
      password
    });

    setMessage(message, "註冊成功，準備前往登入頁", "success");

    setTimeout(function () {
      goTo("./login.html");
    }, 800);
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});