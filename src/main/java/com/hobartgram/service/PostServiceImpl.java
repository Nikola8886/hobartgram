package com.hobartgram.service;

import com.hobartgram.dto.PostRequest;
import com.hobartgram.entity.Post;
import com.hobartgram.entity.User;
import com.hobartgram.repository.PostRepository;
import com.hobartgram.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

	private final PostRepository postRepository;
	private final UserRepository userRepository;

	public PostServiceImpl(PostRepository postRepository, UserRepository userRepository) {
		this.postRepository = postRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Post createPost(PostRequest postRequest) {
		if (postRequest.getContent() == null || postRequest.getContent().isBlank()) {
			throw new IllegalArgumentException("Post content cannot be empty");
		}
		User user = getAuthenticatedUser();
		Post post = new Post();
		post.setContent(postRequest.getContent());
		post.setImageUrl(postRequest.getImageUrl()); // ✅ important
		post.setCreatedBy(user);
		return postRepository.save(post);
	}

	@Override
	public Page<Post> getAllPosts(Pageable pageable) {
		return postRepository.findAllByOrderByCreatedAtDesc(pageable);
	}

	@Override
	public Post getPostById(Integer id) {
		return postRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Post with given ID not found"));
	}

	@Override
	@PreAuthorize("@postSecurity.isPostOwner(#id)")
	public Post updatePost(Integer id, PostRequest postRequest) {
		if (postRequest.getContent() == null || postRequest.getContent().isBlank()) {
			throw new IllegalArgumentException("Post content cannot be empty");
		}
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));
		post.setContent(postRequest.getContent());

		if (postRequest.getImageUrl() != null && !postRequest.getImageUrl().isBlank()) {
			post.setImageUrl(postRequest.getImageUrl());
		}

		return postRepository.save(post);
	}

	@Override
	@PreAuthorize("@postSecurity.isPostOwner(#id)")
	public String deletePost(Integer id) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("Post not found"));
		postRepository.delete(post);
		return "Post was deleted";
	}

	private User getAuthenticatedUser() {
		return userRepository.findByUsername(
			org.springframework.security.core.context.SecurityContextHolder.getContext()
				.getAuthentication()
				.getName()
		).orElseThrow(() -> new EntityNotFoundException("Authenticated user not found in database"));
	}

	@Override
	public List<Post> getAllPostsUnpaged() {
		return postRepository.findAll();
	}
}
