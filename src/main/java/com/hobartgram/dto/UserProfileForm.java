package com.hobartgram.dto;

public class UserProfileForm {

	private String username;
	private String profileImageUrl; // existing or new image path

	public UserProfileForm() {}

	public String getUsername() {
		return username;
	}

	public String getProfileImageUrl() {
		return profileImageUrl;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setProfileImageUrl(String profileImageUrl) {
		this.profileImageUrl = profileImageUrl;
	}
}
