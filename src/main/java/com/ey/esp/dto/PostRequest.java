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
	private String createdByUsername;

	public PostRequest() {
	}

	public PostRequest(Post post) {
		this.id = post.getId();
		this.content = post.getContent();
		this.createdAt = post.getCreatedAt();
		this.updatedAt = post.getUpdatedAt();
		this.userId = post.getCreatedBy().getId();
		this.createdByUsername = post.getCreatedBy().getUsername();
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
}
