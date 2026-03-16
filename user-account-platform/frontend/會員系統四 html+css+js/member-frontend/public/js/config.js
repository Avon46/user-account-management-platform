const isLocal =
  window.location.hostname === "localhost" ||
  window.location.hostname === "127.0.0.1";

export const BASE_URL = isLocal
  ? "http://localhost:8080"
  : "https://member-api-production-10d1.up.railway.app";