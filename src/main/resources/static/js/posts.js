document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.reaction-container').forEach(container => {
    const toggle = container.querySelector('.reaction-toggle');
    const menu = container.querySelector('.reaction-menu');

    toggle.addEventListener('click', (e) => {
      e.stopPropagation();

      // Hide all other menus
      document.querySelectorAll('.reaction-menu').forEach(m => {
        if (m !== menu) m.style.display = 'none';
      });

      // Toggle this one
      menu.style.display = (menu.style.display === 'flex') ? 'none' : 'flex';
    });

    container.querySelectorAll('.reaction-option').forEach(btn => {
      btn.addEventListener('click', () => {
        toggle.innerText = btn.innerText;
        menu.style.display = 'none';

        const postId = container.closest('.post-card').getAttribute('data-post-id');
        const selectedReaction = btn.innerText;

        // Optional: send to backend
        fetch(`/posts/${postId}/react`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ reaction: selectedReaction })
        }).catch(err => console.error("Reaction failed:", err));
      });
    });
  });

  document.addEventListener('click', () => {
    document.querySelectorAll('.reaction-menu').forEach(m => m.style.display = 'none');
  });
});
