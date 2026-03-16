import { resetPasswordApi } from "./api.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("resetPasswordForm");
const message = document.getElementById("message");

const params = new URLSearchParams(window.location.search);
const token = params.get("token");

if (!token) {
  setMessage(message, "缺少重設密碼 token", "error");
}

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const newPassword = document.getElementById("newPassword").value.trim();
  const confirmPassword = document.getElementById("confirmPassword").value.trim();

  if (!token) {
    setMessage(message, "重設密碼 token 無效", "error");
    return;
  }

  if (!newPassword || !confirmPassword) {
    setMessage(message, "請完整填寫所有欄位", "error");
    return;
  }

  if (newPassword.length < 8) {
    setMessage(message, "新密碼至少需要 8 碼", "error");
    return;
  }

  if (newPassword !== confirmPassword) {
    setMessage(message, "新密碼與確認新密碼不一致", "error");
    return;
  }

  setMessage(message, "重設中...");

  try {
    const data = await resetPasswordApi({
      token,
      newPassword
    });

    setMessage(message, data.message || "密碼重設成功，準備返回登入頁", "success");

    setTimeout(function () {
      goTo("./login.html");
    }, 1000);
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});