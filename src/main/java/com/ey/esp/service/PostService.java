package com.ey.esp.service;

import com.ey.esp.entity.Post;
import com.ey.esp.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

	@Autowired
	private PostRepository postRepository;

	public List<Post> getAllPosts() {
		return postRepository.findAll();
	}

	public Optional<Post> getPostById(Long id) {
		return postRepository.findById(id);
	}

	public Post createPost(Post post) {
		System.out.println("Creating post: " + post.getContent());
		return postRepository.save(post);
	}

	public Post updatePost(Long id, Post updatedPost) {
		return postRepository.findById(id).map(post -> {
			post.setContent(updatedPost.getContent());
			post.setCreatedBy(updatedPost.getCreatedBy());
			return postRepository.save(post);
		}).orElseThrow(() -> new RuntimeException("Post not found"));
	}

	public void deletePost(Long id) {
		postRepository.deleteById(id);
	}
}
