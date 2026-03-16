import { getMeApi, updateProfileApi } from "./api.js";
import { requireLogin, bindLogoutButton } from "./guard.js";
import { setMessage, goTo } from "./utils.js";

const form = document.getElementById("editProfileForm");
const message = document.getElementById("message");
const logoutBtn = document.getElementById("logoutBtn");
const nameInput = document.getElementById("name");
const phoneInput = document.getElementById("phone");

if (!requireLogin()) {
  throw new Error("未登入");
}

bindLogoutButton(logoutBtn);
loadProfile();

form.addEventListener("submit", async function (event) {
  event.preventDefault();

  const name = nameInput.value.trim();
  const phone = phoneInput.value.trim();

  if (!name || !phone) {
    setMessage(message, "請完整填寫姓名與電話", "error");
    return;
  }

  setMessage(message, "儲存中...");

  try {
    await updateProfileApi({
      name,
      phone
    });

    setMessage(message, "修改成功，準備返回會員中心", "success");

    setTimeout(function () {
      goTo("./me.html");
    }, 800);
  } catch (error) {
    setMessage(message, error.message, "error");
  }
});

async function loadProfile() {
  setMessage(message, "載入個人資料中...");

  try {
    const data = await getMeApi();

    nameInput.value = data.name || "";
    phoneInput.value = data.phone || "";

    setMessage(message, "資料載入完成", "success");
  } catch (error) {
    setMessage(message, error.message, "error");
  }
}