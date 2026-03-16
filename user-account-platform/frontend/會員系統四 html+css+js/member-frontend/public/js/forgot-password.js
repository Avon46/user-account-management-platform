import { forgotPasswordApi } from "./api.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("forgotPasswordForm");
const message = document.getElementById("message");

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const email = document.getElementById("email").value.trim();

  if (!email) {
    setMessage(message, "請輸入 Email", "error");
    return;
  }

  setMessage(message, "送出中...", "info");

  try {
    const data = await forgotPasswordApi({ email });

    setMessage(
      message,
      data?.message || "已寄出重設密碼信件，請到信箱收信",
      "success"
    );

    setTimeout(function () {
      goTo("./login.html");
    }, 1800);
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});