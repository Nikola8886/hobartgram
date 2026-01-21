package com.hobartgram.service;

import com.hobartgram.dto.CommentRequest;
import com.hobartgram.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {
	Comment createComment(CommentRequest request);

	Comment getCommentById(Integer id);

	Page<Comment> getAllCommentsFromPost(Integer id, Pageable pageable);

	Comment updateComment(Integer id, CommentRequest request);

	String deleteComment(Integer id);
}
