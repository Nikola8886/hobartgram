package com.hobartgram.service;

import com.hobartgram.dto.CommentRequest;
import com.hobartgram.entity.Comment;
import com.hobartgram.entity.Post;
import com.hobartgram.entity.User;
import com.hobartgram.repository.CommentRepository;
import com.hobartgram.repository.PostRepository;
import com.hobartgram.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

	private final CommentRepository commentRepository;
	private final PostRepository postRepository;
	private final UserRepository userRepository;

	public CommentServiceImpl(CommentRepository commentRepository,
							  PostRepository postRepository,
							  UserRepository userRepository) {
		this.commentRepository = commentRepository;
		this.postRepository = postRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Comment createComment(CommentRequest request) {
		Post post = postRepository.findById(request.getPostId())
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));

		User user = getAuthenticatedUser();

		Comment comment = new Comment();
		comment.setPost(post);
		comment.setContent(request.getContent());
		comment.setCreatedBy(user);

		return commentRepository.save(comment);
	}

	@Override
	public Comment getCommentById(Integer id) {
		return commentRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Comment not found"));
	}

	@Override
	public Page<Comment> getAllCommentsFromPost(Integer id, Pageable pageable) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));
		return commentRepository.findByPost(post, pageable);
	}

	@Override
	@PreAuthorize("@commentSecurity.isCommentOwner(#id)")
	public Comment updateComment(Integer id, CommentRequest request) {
		Comment comment = commentRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Comment not found"));
		comment.setContent(request.getContent());
		return commentRepository.save(comment);
	}

	@Override
	@PreAuthorize("@commentSecurity.isCommentOwner(#id)")
	public String deleteComment(Integer id) {
		Comment comment = commentRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Comment not found"));
		commentRepository.delete(comment);
		return "Comment deleted";
	}

	private User getAuthenticatedUser() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return userRepository.findByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));
	}
}
