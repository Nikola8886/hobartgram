package com.ey.esp.dto;

import com.ey.esp.entity.Post;

import java.time.LocalDateTime;

public class PostRequest {

	private Integer id;
	private String content;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Integer userId;

	public PostRequest() {
	}
	public PostRequest(Post post) {
		this.id = post.getId();
		this.content = post.getContent();
		this.createdAt = post.getCreatedAt();
		this.updatedAt = post.getUpdatedAt();
		this.userId = post.getCreatedBy().getId();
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
}
