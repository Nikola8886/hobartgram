package com.hobartgram.service;

import com.hobartgram.configuration.S3Properties;
import com.hobartgram.entity.UploadedFile;
import com.hobartgram.entity.User;
import com.hobartgram.repository.UploadedFileRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetUrlRequest;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.util.Optional;
import java.util.UUID;

@Service
@ConditionalOnBean(software.amazon.awssdk.services.s3.S3Client.class)
public class FileUploadService {

	private final String bucketName;
	private final S3Client s3Client;
	private final S3Properties s3Properties;
	private final UploadedFileRepository uploadedFileRepository;

	public FileUploadService(S3Client s3Client, S3Properties s3Properties, UploadedFileRepository uploadedFileRepository) {
		this.s3Client = s3Client;
		this.s3Properties = s3Properties;
		this.uploadedFileRepository = uploadedFileRepository;
		bucketName = s3Properties.getBucketName();
	}

	public String uploadFile(MultipartFile file, User user) {
		// Create a unique filename (e.g. UUID + original name)
		String originalFilename = file.getOriginalFilename();
		String extension = getExtension(originalFilename);
		String uniqueFilename = UUID.randomUUID() + "." + extension;

		Optional<UploadedFile> existingUploadedFile = uploadedFileRepository.findByUploadedByAndFilenameAndSize(user, originalFilename, file.getSize());
		if (existingUploadedFile.isPresent())
			return existingUploadedFile.get().getUrl();

		// Upload to S3
		PutObjectRequest request = PutObjectRequest.builder()
			.bucket(bucketName)
			.storageClass(s3Properties.getStorageClass())
			.key(uniqueFilename)
			.contentType(file.getContentType())
			.acl(ObjectCannedACL.PUBLIC_READ) // Makes file publicly accessible
			.build();

		try {
			s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

			GetUrlRequest getUrlRequest = GetUrlRequest.builder().bucket(bucketName).key(uniqueFilename).build();
			String url = s3Client.utilities().getUrl(getUrlRequest).toURI().toString();
			uploadedFileRepository.save(new UploadedFile(url, file.getSize(), originalFilename, extension, user));

			return url;
		} catch (Exception e) {
			throw new RuntimeException("Failed to get the URL of the uploaded file", e);
		}

	}

	public Page<UploadedFile> getUploadedFiles(Pageable pageable) {
		return uploadedFileRepository.findAll(pageable);
	}

	public void checkIfUrlExists(String url) {
		if (uploadedFileRepository.findByUrl(url).isEmpty())
			throw new EntityNotFoundException("File with url " + url + " does not exist");
	}

	private String getExtension(String filename) {
		if (filename == null || !filename.contains(".")) return "";
		return filename.substring(filename.lastIndexOf('.') + 1);
	}
}
