package com.ey.esp.controller;

import com.ey.esp.dto.PostRequest;
import com.ey.esp.entity.Post;
import com.ey.esp.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	private final PostService postService;

	public PostController(PostService postService) {
		this.postService = postService;
	}

	@GetMapping
	public ResponseEntity<Page<PostRequest>> getAllPosts(@PageableDefault(size = 10) Pageable pageable) {
		Page<Post> posts = postService.getAllPosts(pageable);
		Page<PostRequest> response = posts.map(PostRequest::new);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<PostRequest> getPostById(@PathVariable Integer id) {
		return postService.getPostById(id)
			.map(post -> ResponseEntity.ok(new PostRequest(post)))
			.orElse(ResponseEntity.notFound().build());
	}


	@PostMapping
	public ResponseEntity<PostRequest> createPost(@Valid @RequestBody PostRequest postRequest) {
		Post createdPost = postService.createPost(postRequest);
		return new ResponseEntity<>(new PostRequest(createdPost), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Post> updatePost(@PathVariable Integer id, @Valid @RequestBody PostRequest postRequest) {
		return ResponseEntity.ok(postService.updatePost(id, postRequest));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePost(@PathVariable Integer id) {
		return ResponseEntity.ok(postService.deletePost(id));
	}
}
