package com.ey.esp.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

	@Column(name="user_name", nullable = false, unique = true)
	private String userName;
	
    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;
    
    @Column(name="bio")
    private String bio;

    @Column(name="email", nullable = false, unique = true)
    private String email;
    
    @Column(name="password")
    private String password;
    
    @Column(name="birthdate")
    private LocalDate birtdate;
    
    @Column(name="address")
    private String address;
    
    @Column(name="phone_number")
    private String phoneNumber;
    
    public User() {
    	
    }

	public User(int id, String userName, String firstName, String lastName, String bio, String email, String password,
			LocalDate birtdate, String address, String phoneNumber) {
		super();
		this.id = id;
		this.userName = userName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.bio = bio;
		this.email = email;
		this.password = password;
		this.birtdate = birtdate;
		this.address = address;
		this.phoneNumber = phoneNumber;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDate getBirtdate() {
		return birtdate;
	}

	public void setBirtdate(LocalDate birtdate) {
		this.birtdate = birtdate;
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

	@Override
	public String toString() {
		return "User [id=" + id + ", userName=" + userName + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", bio=" + bio + ", email=" + email + ", password=" + password + ", birtdate=" + birtdate
				+ ", address=" + address + ", phoneNumber=" + phoneNumber + "]";
	}     
}
