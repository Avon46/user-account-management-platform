import {
  getAdminMembersApi,
  getAdminMemberDetailApi,
  deactivateAdminMemberApi
} from "./api.js";
import { requireAdmin, bindLogoutButton } from "./guard.js";
import { setMessage } from "./utils.js";

const message = document.getElementById("message");
const tableMessage = document.getElementById("tableMessage");
const searchMessage = document.getElementById("searchMessage");
const logoutBtn = document.getElementById("logoutBtn");

const searchForm = document.getElementById("searchForm");
const searchEmailInput = document.getElementById("searchEmail");

const detailCard = document.getElementById("detailCard");
const detailIdText = document.getElementById("detailIdText");
const detailNameText = document.getElementById("detailNameText");
const detailEmailText = document.getElementById("detailEmailText");
const detailPhoneText = document.getElementById("detailPhoneText");
const detailRoleText = document.getElementById("detailRoleText");
const detailStatusText = document.getElementById("detailStatusText");
const detailVipStatusText = document.getElementById("detailVipStatusText");

const memberTableBody = document.getElementById("memberTableBody");

if (!requireAdmin()) {
  throw new Error("非管理員");
}

bindLogoutButton(logoutBtn);
loadMembers();

searchForm.addEventListener("submit", async function (event) {
  event.preventDefault();

  const email = searchEmailInput.value.trim();

  if (!email) {
    setMessage(searchMessage, "請輸入會員 Email", "error");
    return;
  }

  await searchMemberByEmail(email);
});

async function loadMembers() {
  setMessage(message, "管理員驗證成功", "success");
  setMessage(tableMessage, "載入會員列表中...");

  try {
    const data = await getAdminMembersApi();

    memberTableBody.innerHTML = "";

    if (!Array.isArray(data) || data.length === 0) {
      setMessage(tableMessage, "目前沒有會員資料", "error");
      return;
    }

    data.forEach(function (member) {
      const tr = document.createElement("tr");

      const isActive = member.status === "ACTIVE";
      const actionButtonHtml = isActive
        ? `<button class="btn btn-danger btn-sm deactivate-btn" data-email="${member.email}" type="button">停用</button>`
        : `<button class="btn btn-secondary btn-sm" type="button" disabled>已停用</button>`;

      tr.innerHTML = `
        <td>${member.id ?? "-"}</td>
        <td>${member.name || "-"}</td>
        <td>${member.email || "-"}</td>
        <td>${member.phone || "-"}</td>
        <td>${member.role || "-"}</td>
        <td>${member.status || "-"}</td>
        <td>${member.vipStatus || "-"}</td>
        <td>${actionButtonHtml}</td>
      `;

      memberTableBody.appendChild(tr);
    });

    bindDeactivateButtons();
    setMessage(tableMessage, "會員列表載入完成", "success");
  } catch (error) {
    setMessage(tableMessage, error.message, "error");
  }
}

function bindDeactivateButtons() {
  const buttons = document.querySelectorAll(".deactivate-btn");

  buttons.forEach(function (button) {
    button.addEventListener("click", async function () {
      const email = button.dataset.email;

      const confirmed = window.confirm(`確定要停用會員 ${email} 嗎？`);

      if (!confirmed) {
        return;
      }

      try {
        button.disabled = true;
        button.textContent = "停用中...";

        await deactivateAdminMemberApi(email);

        setMessage(tableMessage, `會員 ${email} 已停用`, "success");

        if (detailEmailText.textContent === email) {
          detailStatusText.textContent = "INACTIVE";
        }

        await loadMembers();
      } catch (error) {
        button.disabled = false;
        button.textContent = "停用";
        setMessage(tableMessage, error.message, "error");
      }
    });
  });
}

async function searchMemberByEmail(email) {
  setMessage(searchMessage, "查詢中...");
  detailCard.classList.add("hidden");

  try {
    const data = await getAdminMemberDetailApi(email);

    detailIdText.textContent = data.id ?? "-";
    detailNameText.textContent = data.name || "-";
    detailEmailText.textContent = data.email || "-";
    detailPhoneText.textContent = data.phone || "-";
    detailRoleText.textContent = data.role || "-";
    detailStatusText.textContent = data.status || "-";
    detailVipStatusText.textContent = data.vipStatus || "-";

    detailCard.classList.remove("hidden");
    setMessage(searchMessage, "會員查詢成功", "success");
  } catch (error) {
    setMessage(searchMessage, error.message, "error");
  }
}