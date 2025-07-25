package com.ey.esp.repository;

import com.ey.esp.entity.UploadedFile;
import com.ey.esp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UploadedFileRepository extends JpaRepository<UploadedFile, Long> {

	Optional<UploadedFile> findByUploadedByAndFilenameAndSize(User uploadedBy,  String filename, Long size);

	Optional<UploadedFile> findByUrl(String url);
}
