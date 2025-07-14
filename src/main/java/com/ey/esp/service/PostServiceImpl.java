package com.ey.esp.service;

import com.ey.esp.dto.PostRequest;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.User;
import com.ey.esp.repository.PostRepository;
import com.ey.esp.repository.UserRepository;
import com.ey.esp.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
			throw new RuntimeException("Post content cannot be empty");
		}
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !(auth.getPrincipal() instanceof org.springframework.security.core.userdetails.User)) {
			throw new RuntimeException("Authentication failed");
		}
		org.springframework.security.core.userdetails.User userDetails =
			(org.springframework.security.core.userdetails.User) auth.getPrincipal();
		Optional<User> optionalUser = userRepository.findByUsername(userDetails.getUsername());
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("Authenticated user not found in database");
		}
		Post post = new Post();
		post.setContent(postRequest.getContent());
		post.setCreatedBy(optionalUser.get());
		return postRepository.save(post);
	}

	@Override
	public Page<Post> getAllPosts(Pageable pageable) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		org.springframework.security.core.userdetails.User userDetails =
			(org.springframework.security.core.userdetails.User) auth.getPrincipal();
		Optional<User> optionalUser = userRepository.findByUsername(userDetails.getUsername());
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("User not found");
		}
		return postRepository.findByCreatedBy(optionalUser.get(), pageable);
	}

	@Override
	public Optional<Post> getPostById(Integer id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		org.springframework.security.core.userdetails.User userDetails =
			(org.springframework.security.core.userdetails.User) auth.getPrincipal();
		Optional<User> optionalUser = userRepository.findByUsername(userDetails.getUsername());
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("User not found");
		}
		Optional<Post> post = postRepository.findById(id);
		if (post.isEmpty()) {
			throw new RuntimeException("Post with given ID not found");
		}
		if (!post.get().getCreatedBy().getId().equals(optionalUser.get().getId())) {
			throw new RuntimeException("Access denied: not the owner of this post");
		}
		return post;
	}

	@Override
	public Post updatePost(Integer id, PostRequest postRequest) {
		if (postRequest.getContent() == null || postRequest.getContent().isBlank()) {
			throw new RuntimeException("Post content cannot be empty");
		}
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Post not found"));
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		org.springframework.security.core.userdetails.User userDetails =
			(org.springframework.security.core.userdetails.User) auth.getPrincipal();
		Optional<User> optionalUser = userRepository.findByUsername(userDetails.getUsername());
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("User not found");
		}
		if (!post.getCreatedBy().getId().equals(optionalUser.get().getId())) {
			throw new RuntimeException("You are not authorized to update this post");
		}
		post.setContent(postRequest.getContent());
		return postRepository.save(post);
	}

	@Override
	public String deletePost(Integer id) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Post not found"));
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		org.springframework.security.core.userdetails.User userDetails =
			(org.springframework.security.core.userdetails.User) auth.getPrincipal();
		Optional<User> optionalUser = userRepository.findByUsername(userDetails.getUsername());
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("User not found");
		}
		if (!post.getCreatedBy().getId().equals(optionalUser.get().getId())) {
			throw new RuntimeException("You are not authorized to delete this post");
		}
		postRepository.delete(post);
		return "Post was deleted";
	}
}
