import { BASE_URL } from "./config.js";
import { getToken, clearAuth } from "./auth.js";

async function request(path, options = {}) {
  const headers = {
    ...(options.headers || {})
  };

  const token = getToken();

  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const url = `${BASE_URL}${path}`;
  console.log("BASE_URL =", BASE_URL);
  console.log("request url =", url);
  console.log("request options =", {
    ...options,
    headers
  });

  let response;

  try {
    response = await fetch(url, {
      ...options,
      headers
    });
  } catch (networkError) {
    console.error("network error =", networkError);
    throw new Error("連不到後端，請檢查 BASE_URL、後端是否啟動、或 CORS");
  }

  const data = await response.json().catch(() => null);

  console.log("response status =", response.status);
  console.log("response data =", data);

  if (!response.ok) {
    if (response.status === 401) {
      clearAuth();
    }

    throw new Error(data?.message || `請求失敗，狀態碼 ${response.status}`);
  }

  return data;
}

export function loginApi(payload) {
  return request("/api/members/login", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}

export function registerApi(payload) {
  return request("/api/members/register", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}

export function getMeApi() {
  return request("/api/members/me", {
    method: "GET"
  });
}

export function updateProfileApi(payload) {
  return request("/api/members/me/profile", {
    method: "PUT",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}

export function changePasswordApi(payload) {
  return request("/api/members/me/password", {
    method: "PATCH",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}

export function getAdminMembersApi() {
  return request("/api/admin/members", {
    method: "GET"
  });
}
export function getAdminMemberDetailApi(email) {
  const encodedEmail = encodeURIComponent(email);

  return request(`/api/admin/members/detail?email=${encodedEmail}`, {
    method: "GET"
  });
}

export function deactivateAdminMemberApi(email) {
  const encodedEmail = encodeURIComponent(email);

  return request(`/api/admin/members/deactivate?email=${encodedEmail}`, {
    method: "PATCH"
  });
}

export function forgotPasswordApi(payload) {
  return request("/api/password/forgot", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}

export function resetPasswordApi(payload) {
  return request("/api/password/reset", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });
}
