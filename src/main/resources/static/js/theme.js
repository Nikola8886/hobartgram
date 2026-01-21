document.addEventListener('DOMContentLoaded', () => {
  const switchBtn = document.getElementById('switchThemeBtn');
  const menuToggle = document.getElementById('menuToggle');
  const navbar = document.getElementById('navbar');

  // Persisted theme
  const saved = localStorage.getItem('hobartgram-theme');
  if (saved === 'dark') document.body.classList.add('dark-theme');

  if (switchBtn) {
    switchBtn.addEventListener('click', () => {
      document.body.classList.toggle('dark-theme');
      localStorage.setItem('hobartgram-theme',
        document.body.classList.contains('dark-theme') ? 'dark' : 'light'
      );
    });
  }

  if (menuToggle && navbar) {
    menuToggle.addEventListener('click', () => {
      const open = navbar.classList.toggle('show');
      menuToggle.setAttribute('aria-expanded', String(open));
    });
  }
});
