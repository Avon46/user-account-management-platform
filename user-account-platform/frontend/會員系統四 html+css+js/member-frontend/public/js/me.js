import { getMeApi } from "./api.js";
import { getEmail, getRole } from "./auth.js";
import { requireLogin, bindLogoutButton } from "./guard.js";
import { setMessage } from "./utils.js";

const message = document.getElementById("message");
const logoutBtn = document.getElementById("logoutBtn");
const headerUserText = document.getElementById("headerUserText");
const adminEntry = document.getElementById("adminEntry");

const idText = document.getElementById("idText");
const nameText = document.getElementById("nameText");
const emailText = document.getElementById("emailText");
const phoneText = document.getElementById("phoneText");
const roleText = document.getElementById("roleText");
const statusText = document.getElementById("statusText");
const vipStatusText = document.getElementById("vipStatusText");

if (!requireLogin()) {
  throw new Error("未登入");
}

bindLogoutButton(logoutBtn);

headerUserText.textContent = `目前登入者：${getEmail()}`;

if (getRole() === "ADMIN") {
  adminEntry.classList.remove("hidden");
}

loadMe();

async function loadMe() {
  setMessage(message, "載入會員資料中...");

  try {
    const data = await getMeApi();

    idText.textContent = data.id ?? "-";
    nameText.textContent = data.name || "-";
    emailText.textContent = data.email || "-";
    phoneText.textContent = data.phone || "-";
    roleText.textContent = data.role || "-";
    statusText.textContent = data.status || "-";
    vipStatusText.textContent = data.vipStatus || "-";

    setMessage(message, "資料載入完成", "success");
  } catch (error) {
    setMessage(message, error.message, "error");
  }
}