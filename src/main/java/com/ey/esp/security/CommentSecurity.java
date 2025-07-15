package com.ey.esp.security;

import com.ey.esp.entity.Comment;
import com.ey.esp.entity.User;
import com.ey.esp.repository.CommentRepository;
import com.ey.esp.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CommentSecurity {

	private final CommentRepository commentRepository;
	private final UserRepository userRepository;

	public CommentSecurity(CommentRepository commentRepository, UserRepository userRepository) {
		this.commentRepository = commentRepository;
		this.userRepository = userRepository;
	}

	public boolean isCommentOwner(Integer commentId) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !auth.isAuthenticated()) return false;

		String username = auth.getName();
		Optional<User> optionalUser = userRepository.findByUsername(username);
		Optional<Comment> optionalComment = commentRepository.findById(commentId);

		return optionalUser.isPresent() && optionalComment.isPresent()
			&& optionalComment.get().getCreatedBy().getId().equals(optionalUser.get().getId());
	}
}
