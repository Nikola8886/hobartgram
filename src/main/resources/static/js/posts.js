document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.reaction-container').forEach(container => {
    const toggle = container.querySelector('.reaction-toggle');
    const menu = container.querySelector('.reaction-menu');

    toggle.addEventListener('click', (e) => {
      e.stopPropagation();

      document.querySelectorAll('.reaction-menu').forEach(m => {
        if (m !== menu) m.style.display = 'none';
      });

      menu.style.display = (menu.style.display === 'flex') ? 'none' : 'flex';
    });

    container.querySelectorAll('.reaction-option').forEach(btn => {
      btn.addEventListener('click', () => {
        toggle.innerText = btn.innerText;
        menu.style.display = 'none';

        const postId = container.closest('.post-card').getAttribute('data-post-id');
        const selectedReaction = btn.innerText;

        fetch(`/posts/${postId}/react`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ reaction: selectedReaction })
        }).catch(err => console.error("Reaction failed:", err));
      });
    });

  document.addEventListener('click', () => {
    document.querySelectorAll('.reaction-menu').forEach(m => m.style.display = 'none');
  });

  function timeAgo(date) {
      const seconds = Math.floor((new Date() - new Date(date)) / 1000);
      const intervals = [
        { label: 'year', seconds: 31536000 },
        { label: 'month', seconds: 2592000 },
        { label: 'week', seconds: 604800 },
        { label: 'day', seconds: 86400 },
        { label: 'hour', seconds: 3600 },
        { label: 'minute', seconds: 60 },
        { label: 'second', seconds: 1 }
      ];

      for (const interval of intervals) {
        const count = Math.floor(seconds / interval.seconds);
        if (count >= 1) {
          return `${count} ${interval.label}${count !== 1 ? 's' : ''} ago`;
        }
      }
      return 'just now';
    }

    document.querySelectorAll('.post-time').forEach(el => {
      const timestamp = el.getAttribute('data-timestamp');
      if (timestamp) {
        el.innerText = timeAgo(timestamp);
      }
    });
  });
});
