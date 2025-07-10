package com.ey.esp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;

public class PostRequest {

	@NotBlank(message = "Content must not be blank")
	@Size(min = 5, max = 1000, message = "Content must be between 5 and 1000 characters")
	private String content;
	@NotNull(message = "Created by must be provided")
	@Min(value = 1, message = "Created by must be a valid user ID")
	private Long createdBy;

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
}
