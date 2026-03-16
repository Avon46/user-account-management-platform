import { forgotPasswordApi } from "./api.js";
import { setMessage } from "./utils.js";

const form = document.getElementById("forgotPasswordForm");
const message = document.getElementById("message");
const resultCard = document.getElementById("resultCard");
const expiresAtText = document.getElementById("expiresAtText");

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const email = document.getElementById("email").value.trim();

  if (!email) {
    setMessage(message, "請輸入 Email", "error");
    return;
  }

  setMessage(message, "送出中...");
  resultCard.classList.add("hidden");

  try {
    const data = await forgotPasswordApi({ email });

    setMessage(message, data.message || "已寄出重設密碼信件", "success");
    expiresAtText.textContent = data.expiresAt || "-";
    resultCard.classList.remove("hidden");
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});