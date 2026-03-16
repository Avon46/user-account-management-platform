import { isLoggedIn, getRole, clearAuth } from "./auth.js";
import { goTo } from "./utils.js";

export function requireLogin() {
  if (!isLoggedIn()) {
    goTo("./login.html");
    return false;
  }

  return true;
}

export function requireAdmin() {
  if (!isLoggedIn()) {
    goTo("./login.html");
    return false;
  }

  if (getRole() !== "ADMIN") {
    goTo("./me.html");
    return false;
  }

  return true;
}

export function bindLogoutButton(buttonElement) {
  buttonElement.addEventListener("click", function () {
    clearAuth();
    goTo("./login.html");
  });
}