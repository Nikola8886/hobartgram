package com.hobartgram.dto;

public class UserProfileDto {
	private String username;
	private String profileImageUrl;

	UserProfileDto() {
	}

	public UserProfileDto(String username, String profileImageUrl) {
		this.username = username;
		this.profileImageUrl = profileImageUrl;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getProfileImageUrl() {
		return profileImageUrl;
	}

	public void setProfileImageUrl(String profileImageUrl) {
		this.profileImageUrl = profileImageUrl;
	}
}
