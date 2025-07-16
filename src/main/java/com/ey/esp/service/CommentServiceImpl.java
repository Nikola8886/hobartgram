package com.ey.esp.service;

import com.ey.esp.dto.CommentRequest;
import com.ey.esp.entity.Comment;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.User;
import com.ey.esp.repository.CommentRepository;
import com.ey.esp.repository.PostRepository;
import com.ey.esp.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

	private final CommentRepository commentRepository;
	private final PostRepository postRepository;
	private final UserRepository userRepository;

	public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
		this.commentRepository = commentRepository;
		this.postRepository = postRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Comment createComment(CommentRequest request) {
		User user = getAuthenticatedUser();
		Post post = postRepository.findById(request.getPostId())
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));

		Comment comment = new Comment();
		comment.setContent(request.getContent());
		comment.setPost(post);
		comment.setCreatedBy(user);

		return commentRepository.save(comment);
	}

	private CommentRequest mapToDto(Comment comment) {
		CommentRequest dto = new CommentRequest();
		dto.setPostId(comment.getPost().getId());
		dto.setContent(comment.getContent());
		dto.setPostContent(comment.getPost().getContent());
		return dto;
	}
	
	@Override
	public Page<CommentRequest> getCurrentUserComments(Pageable pageable) {
		User user = getAuthenticatedUser();
		return commentRepository.findByCreatedBy(user, pageable)
			.map(this::mapToDto);
	}

	@Override
	public Page<CommentRequest> getAllComments(Pageable pageable) {
		return commentRepository.findAll(pageable)
			.map(this::mapToDto);
	}

	@Override
	@PreAuthorize("@commentSecurity.isCommentOwner(#id)")
	public Optional<CommentRequest> getCommentById(Integer id) {
		return commentRepository.findById(id)
			.map(this::mapToDto)
			.or(() -> {
				throw new EntityNotFoundException("Comment not found");
			});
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
		String username = org.springframework.security.core.context.SecurityContextHolder
			.getContext().getAuthentication().getName();
		return userRepository.findByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));
	}
}

