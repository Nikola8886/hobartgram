package com.ey.esp.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "uploaded_files")
public class UploadedFile {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "url", nullable = false, unique = true)
	private String url;

	@Column(name = "size", nullable = false)
	private Long size;

	@Column(name = "filename", nullable = false, unique = true)
	private String filename;

	@Column(name = "extension", nullable = false)
	private String extension;

	@Column(name = "uploaded_at", nullable = false)
	private LocalDateTime uploadedAt = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "uploaded_by")
	private User uploadedBy;

	public UploadedFile() {}

	public UploadedFile(String url, Long size, String filename, String extension, User uploadedBy) {
		this.url = url;
		this.size = size;
		this.filename = filename;
		this.extension = extension;
		this.uploadedBy = uploadedBy;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Long getSize() {
		return size;
	}

	public void setSize(Long size) {
		this.size = size;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	public User getUploadedBy() {
		return uploadedBy;
	}

	public void setUploadedBy(User uploadedBy) {
		this.uploadedBy = uploadedBy;
	}
}
