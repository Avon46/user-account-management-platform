export function setMessage(element, text, type = "") {
  element.textContent = text;
  element.className = "message";

  if (type === "success") {
    element.classList.add("message-success");
  }

  if (type === "error") {
    element.classList.add("message-error");
  }
}

export function goTo(path) {
  window.location.href = path;
}