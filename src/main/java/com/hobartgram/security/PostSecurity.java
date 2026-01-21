package com.hobartgram.security;

import com.hobartgram.entity.Post;
import com.hobartgram.entity.User;
import com.hobartgram.repository.PostRepository;
import com.hobartgram.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PostSecurity {

	private final PostRepository postRepository;
	private final UserRepository userRepository;

	public PostSecurity(PostRepository postRepository, UserRepository userRepository) {
		this.postRepository = postRepository;
		this.userRepository = userRepository;
	}

	public boolean isPostOwner(Integer postId) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !auth.isAuthenticated()) return false;

		String username = auth.getName();
		Optional<User> optionalUser = userRepository.findByUsername(username);
		Optional<Post> optionalPost = postRepository.findById(postId);

		return optionalUser.isPresent()
			&& optionalPost.isPresent()
			&& optionalPost.get().getCreatedBy().getId().equals(optionalUser.get().getId());
	}
}
