package com.hobartgram.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class PatchUserRequest {

	@Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
	private String username;

	@Size(max = 15, message = "First name must be under 15 characters")
	private String firstName;

	@Size(max = 15, message = "Last name must be under 15 characters")
	private String lastName;

	@Size(max = 300, message = "Bio must be under 300 characters")
	private String bio;

	@Past(message = "Birthdate must be in the past")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthdate;

	private String address;

	@Pattern(regexp = "^\\+?[0-9 ]{7,20}$", message = "Invalid phone number")
	private String phoneNumber;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public LocalDate getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(LocalDate birthdate) {
		this.birthdate = birthdate;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
}
