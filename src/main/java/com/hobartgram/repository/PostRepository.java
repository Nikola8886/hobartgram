package com.hobartgram.repository;

import com.hobartgram.entity.Post;
import com.hobartgram.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Integer> {

	Page<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);

	Page<Post> findByCreatedByOrderByCreatedAtDesc(User user, Pageable pageable);}
