const USER_STORAGE_KEY = "lugulake_mvp_user";
const API_BASE = localStorage.getItem("apiBase") || "http://localhost:8080";

function loadUser() {
  const raw = localStorage.getItem(USER_STORAGE_KEY);
  if (!raw) {
    return { nickname: "游客", phone: "" };
  }
  return JSON.parse(raw);
}

function saveUser(user) {
  localStorage.setItem(USER_STORAGE_KEY, JSON.stringify(user));
}

function formatDate(date) {
  return date.toISOString().split("T")[0];
}

function getDateRange(start, end) {
  const dates = [];
  const current = new Date(start);
  const last = new Date(end);
  while (current < last) {
    dates.push(formatDate(current));
    current.setDate(current.getDate() + 1);
  }
  return dates;
}

async function apiRequest(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: {
      "Content-Type": "application/json"
    },
    ...options
  });
  if (!response.ok) {
    const error = await response.json().catch(() => ({}));
    const message = error.message || "请求失败";
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}

async function apiGet(path) {
  return apiRequest(path);
}

async function apiPost(path, body) {
  return apiRequest(path, { method: "POST", body: JSON.stringify(body) });
}

async function apiPatch(path, body) {
  return apiRequest(path, { method: "PATCH", body: JSON.stringify(body) });
}
