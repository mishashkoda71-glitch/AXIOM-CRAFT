const dialog = document.getElementById("authDialog");
document.querySelectorAll("[data-open-auth]").forEach((button) => {
  button.addEventListener("click", () => {
    if (typeof dialog.showModal === "function") dialog.showModal();
  });
});
document.querySelectorAll("[data-close-auth]").forEach((button) => {
  button.addEventListener("click", () => dialog.close());
});
dialog.addEventListener("click", (event) => {
  if (event.target === dialog) dialog.close();
});
