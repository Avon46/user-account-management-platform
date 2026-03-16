import { changePasswordApi } from "./api.js";
import { requireLogin, bindLogoutButton } from "./guard.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("changePasswordForm");
const message = document.getElementById("message");
const logoutBtn = document.getElementById("logoutBtn");

if (!requireLogin()) {
  throw new Error("未登入");
}

bindLogoutButton(logoutBtn);

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const oldPassword = document.getElementById("oldPassword").value.trim();
  const newPassword = document.getElementById("newPassword").value.trim();
  const confirmPassword = document.getElementById("confirmPassword").value.trim();

  if (!oldPassword || !newPassword || !confirmPassword) {
    setMessage(message, "請完整填寫所有欄位", "error");
    return;
  }

  if (newPassword !== confirmPassword) {
    setMessage(message, "新密碼與確認新密碼不一致", "error");
    return;
  }

  setMessage(message, "更新密碼中...");

  try {
    await changePasswordApi({
      oldPassword,
      newPassword
    });

    form.reset();
    setMessage(message, "密碼更新成功，準備返回會員中心", "success");

    setTimeout(function () {
      goTo("./me.html");
    }, 800);
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});