package com.ey.esp.service;

import com.ey.esp.dto.CommentRequest;
import com.ey.esp.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CommentService {
	Comment createComment(CommentRequest request);
	Page<Comment> getCurrentUserComments(Pageable pageable);
	Page<Comment> getAllComments(Pageable pageable);
	Optional<Comment> getCommentById(Integer id);
	Comment updateComment(Integer id, CommentRequest request);
	String deleteComment(Integer id);
}
