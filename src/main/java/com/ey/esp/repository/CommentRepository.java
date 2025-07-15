package com.ey.esp.repository;

import com.ey.esp.entity.Comment;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

	Page<Comment> findByPost(Post post, Pageable pageable);

	Page<Comment> findByCreatedBy(User user, Pageable pageable);
}
