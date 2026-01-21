package com.hobartgram.dto;

import com.hobartgram.entity.Post;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class PostRequest {

	private Integer id;

	@Size(min = 1, max = 1000, message = "Content must be between 1 and 1000 characters")
	private String content;

	// optional: image path or URL
	private String imageUrl;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Integer userId;
	private String createdByUsername;

	public PostRequest() {
	}

	public PostRequest(Post post) {
		this.id = post.getId();
		this.content = post.getContent();
		this.imageUrl = post.getImageUrl();
		this.createdAt = post.getCreatedAt();
		this.updatedAt = post.getUpdatedAt();
		if (post.getCreatedBy() != null) {
			this.userId = post.getCreatedBy().getId();
			this.createdByUsername = post.getCreatedBy().getUsername();
		}
	}

	public Integer getId() {
		return id;
	}

	public String getContent() {
		return content;
	}

	public String getImageUrl() {
		return imageUrl;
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

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public void setCreatedByUsername(String createdByUsername) {
		this.createdByUsername = createdByUsername;
	}
}
