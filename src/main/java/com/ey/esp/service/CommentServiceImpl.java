package com.ey.esp.service;

import com.ey.esp.dto.CommentRequest;
import com.ey.esp.entity.Comment;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.User;
import com.ey.esp.repository.CommentRepository;
import com.ey.esp.repository.PostRepository;
import com.ey.esp.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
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
	private final ModelMapper modelMapper;

	public CommentServiceImpl(CommentRepository commentRepository,
							  PostRepository postRepository, UserRepository userRepository, ModelMapper modelMapper) {
		this.commentRepository = commentRepository;
		this.postRepository = postRepository;
		this.userRepository = userRepository;
		this.modelMapper = modelMapper;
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

	@Override
	public Comment getCommentById(Integer id) {
		return commentRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Comment not found"));
	}

	@Override
	public Page<CommentRequest> getAllCommentsFromPost(Integer id, Pageable pageable) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));
		return commentRepository.findByPost(post, pageable)
			.map(comment -> modelMapper.map(comment, CommentRequest.class));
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

