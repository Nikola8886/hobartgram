package com.ey.esp.dto;

import com.ey.esp.entity.Post;
import jakarta.validation.constraints.Size;

import java.time.Duration;
import java.time.LocalDateTime;

public class PostRequest {

	private Integer id;

	@Size(min = 1, max = 1000, message = "Content must be between 1 and 1000 characters")
	private String content;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Integer userId;

	// 🔽 Add these two for displaying post info
	private String createdByUsername;
	private String timeAgo;

	public PostRequest() {
	}

	public PostRequest(Post post) {
		this.id = post.getId();
		this.content = post.getContent();
		this.createdAt = post.getCreatedAt();
		this.updatedAt = post.getUpdatedAt();
		this.userId = post.getCreatedBy().getId();
		this.createdByUsername = post.getCreatedBy().getUsername();
		this.timeAgo = calculateTimeAgo(post.getCreatedAt());
	}

	private String calculateTimeAgo(LocalDateTime createdAt) {
		Duration duration = Duration.between(createdAt, LocalDateTime.now());
		long seconds = duration.getSeconds();

		if (seconds < 60) return "Just now";
		if (seconds < 3600) return seconds / 60 + "m";
		if (seconds < 86400) return seconds / 3600 + "h";
		if (seconds < 2592000) return seconds / 86400 + "d";
		if (seconds < 31536000) return seconds / 2592000 + "mo";
		return seconds / 31536000 + "y";
	}

	public Integer getId() {
		return id;
	}

	public String getContent() {
		return content;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public Integer getUserId() {
		return userId;
	}

	public String getCreatedByUsername() {
		return createdByUsername;
	}

	public String getTimeAgo() {
		return timeAgo;
	}
}
