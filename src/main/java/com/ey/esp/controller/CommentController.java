package com.ey.esp.controller;

import com.ey.esp.dto.CommentRequest;
import com.ey.esp.dto.CustomResponse;
import com.ey.esp.entity.Comment;
import com.ey.esp.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

	private final CommentService commentService;

	public CommentController(CommentService commentService) {
		this.commentService = commentService;
	}

	@GetMapping("/post/{id}")
	public ResponseEntity<CustomResponse<Page<CommentRequest>>> getAllCommentsFromPost(@PathVariable Integer id, @PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse
			.successOf(commentService.getAllCommentsFromPost(id, pageable), "Comments fetched from post " + id));
	}

	@PostMapping("/create")
	public ResponseEntity<CustomResponse<Comment>> createComment(@Valid @RequestBody CommentRequest request) {
		return ResponseEntity.ok(CustomResponse
			.successOf(commentService.createComment(request), "Comment created successfully", HttpStatus.CREATED));
	}

	@PatchMapping("/update/{id}")
	public ResponseEntity<CustomResponse<Comment>> updateComment(@PathVariable Integer id, @Valid @RequestBody CommentRequest request) {
		return ResponseEntity.ok(CustomResponse
			.successOf(commentService.updateComment(id, request), "Comment " + id + " updated successfully"));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteComment(@PathVariable Integer id) {
		return ResponseEntity.ok(CustomResponse.successMessage(commentService.deleteComment(id)));
	}
}
