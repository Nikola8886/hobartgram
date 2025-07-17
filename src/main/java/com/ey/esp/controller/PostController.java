package com.ey.esp.controller;

import com.ey.esp.dto.CustomResponse;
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
	public ResponseEntity<CustomResponse<Page<Post>>> getAllPosts(@PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(postService.getAllPosts(pageable), "Fetched posts successfully"));
	}

	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> getPostById(@PathVariable Integer id) {
		return postService.getPostById(id)
			.map(post -> ResponseEntity.ok(CustomResponse.successMessage(post.toString())))
			.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(CustomResponse.errorOf("Post not found", HttpStatus.NOT_FOUND)));
	}

	@PostMapping
	public ResponseEntity<CustomResponse<Post>> createPost(@Valid @RequestBody PostRequest postRequest) {
		return ResponseEntity.ok(CustomResponse.successOf(postService.createPost(postRequest), "Post created successfully", HttpStatus.CREATED));
	}

	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Post>> updatePost(@PathVariable Integer id, @Valid @RequestBody PostRequest postRequest) {
		return ResponseEntity.ok(CustomResponse.successOf(postService.updatePost(id, postRequest), "Post updated successfully"));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deletePost(@PathVariable Integer id) {
		return ResponseEntity.ok(CustomResponse.successMessage(postService.deletePost(id)));
	}
}
