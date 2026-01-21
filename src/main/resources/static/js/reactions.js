document.addEventListener("DOMContentLoaded", () => {

    document.querySelectorAll(".reaction-option").forEach(option => {

        option.addEventListener("click", async function () {

            const reactionType = this.dataset.reaction;  // LOVE, HAHA, WOW...
            const emoji = this.dataset.emoji;            // ❤️ 😂 😮 ...
            const postCard = this.closest("[data-post-id]");
            const postId = postCard?.dataset.postId;

            if (!postId) return;

            // Send to backend (adjust URL if your endpoint differs)
            try {
                await fetch(`/api/reactions/react/${postId}?reactionType=${reactionType}`, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    }
                });
            } catch (e) {
                console.error("Reaction error", e);
            }

            // Update UI: change main button emoji
            const toggleButton = postCard.querySelector(".reaction-toggle");
            if (toggleButton) {
                toggleButton.textContent = emoji;
            }
        });
    });
});
