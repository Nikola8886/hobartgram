document.addEventListener('DOMContentLoaded', () => {
  const switchBtnFooter = document.getElementById('switchThemeBtnFooter');
  const switchBtn = document.getElementById('switchThemeBtn');
  const menuToggle = document.getElementById('menuToggle');
  const navbar = document.getElementById('navbar');

  if (switchBtnFooter) {
    switchBtnFooter.addEventListener('click', () => {
      document.body.classList.toggle('dark-theme');
    });
  }

  if (switchBtn) {
    switchBtn.addEventListener('click', () => {
      document.body.classList.toggle('dark-theme');
    });
  }

  if (menuToggle && navbar) {
    menuToggle.addEventListener('click', () => {
      navbar.classList.toggle('show');
    });
  }
});
