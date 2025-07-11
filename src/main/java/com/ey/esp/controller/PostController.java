package com.ey.esp.controller;

import com.ey.esp.dto.PostRequest;
import com.ey.esp.entity.Post;
import com.ey.esp.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	private final PostService postService;

	public PostController(PostService postService) {
		this.postService = postService;
	}

	@GetMapping
	public ResponseEntity<List<Post>> getAllPosts(@PageableDefault(size = 10) Pageable pageable) {
		List<Post> posts = postService.getAllPosts(pageable);
		return ResponseEntity.ok(posts);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Post> getPostById(@PathVariable Long id) {
		return postService.getPostById(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Post> createPost(@Valid @RequestBody PostRequest postRequest) {
		Post post = new Post();
		post.setContent(postRequest.getContent());
		post.setCreatedBy(postRequest.getCreatedBy()); // TODO: Replace with authenticated user ID
		Post created = postService.createPost(post);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Post> updatePost(@PathVariable Long id, @Valid @RequestBody PostRequest postRequest) {
		Post post = new Post();
		post.setContent(postRequest.getContent());
		post.setCreatedBy(postRequest.getCreatedBy()); // TODO: Replace with authenticated user ID
		Post updated = postService.updatePost(id, post);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletePost(@PathVariable Long id) {
		// TODO: Add authentication check to verify post ownership
		postService.deletePost(id);
		return ResponseEntity.noContent().build();
	}
}
