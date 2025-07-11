package com.ey.esp.service;

import com.ey.esp.entity.Post;
import com.ey.esp.repository.PostRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PostService {

	private final PostRepository postRepository;

	public PostService(PostRepository postRepository) {
		this.postRepository = postRepository;
	}

	public List<Post> getAllPosts(Pageable pageable) {
		return postRepository.findAll(pageable).getContent();
	}

	public Optional<Post> getPostById(Long id) {
		return postRepository.findById(id);
	}

	public Post createPost(Post post) {
		return postRepository.save(post);
	}

	public Post updatePost(Long id, Post updatedPost) {
		return postRepository.findById(id)
			.map(existingPost -> {
				existingPost.setContent(updatedPost.getContent());
				existingPost.setCreatedBy(updatedPost.getCreatedBy()); // TODO: Auth check
				return postRepository.save(existingPost);
			})
			.orElseThrow(() -> new NoSuchElementException("Post not found"));
	}

	public void deletePost(Long id) {
		postRepository.deleteById(id);
	}
}
