const TOKEN_KEY = "accessToken";
const ROLE_KEY = "role";
const EMAIL_KEY = "email";

export function saveAuth(authData) {
  const accessToken = authData.accessToken || "";
  const role = authData.member?.role || "";
  const email = authData.member?.email || "";

  localStorage.setItem(TOKEN_KEY, accessToken);
  localStorage.setItem(ROLE_KEY, role);
  localStorage.setItem(EMAIL_KEY, email);
}

export function getToken() {
  return localStorage.getItem(TOKEN_KEY) || "";
}

export function getRole() {
  return localStorage.getItem(ROLE_KEY) || "";
}

export function getEmail() {
  return localStorage.getItem(EMAIL_KEY) || "";
}

export function isLoggedIn() {
  return !!getToken();
}

export function clearAuth() {
  localStorage.removeItem(TOKEN_KEY);
  localStorage.removeItem(ROLE_KEY);
  localStorage.removeItem(EMAIL_KEY);
}