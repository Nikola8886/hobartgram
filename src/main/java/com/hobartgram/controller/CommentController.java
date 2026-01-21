package com.hobartgram.controller;

import com.hobartgram.dto.CommentRequest;
import com.hobartgram.dto.CustomResponse;
import com.hobartgram.entity.Comment;
import com.hobartgram.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

	private final CommentService commentService;

	public CommentController(CommentService commentService) {
		this.commentService = commentService;
	}

	@GetMapping("/post/{id}")
	public ResponseEntity<CustomResponse<Page<Comment>>> getCommentsFromPost(
		@PathVariable Integer id,
		@PageableDefault(size = 15) Pageable pageable) {

		Page<Comment> comments = commentService.getAllCommentsFromPost(id, pageable);
		return ResponseEntity.ok(
			CustomResponse.successOf(comments, "Comments fetched from post " + id)
		);
	}

	@PostMapping("/create")
	public ResponseEntity<CustomResponse<Comment>> createComment(@Valid @RequestBody CommentRequest request) {
		Comment created = commentService.createComment(request);
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(CustomResponse.successOf(created, "Comment created successfully", HttpStatus.CREATED));
	}

	@PatchMapping("/update/{id}")
	public ResponseEntity<CustomResponse<Comment>> updateComment(
		@PathVariable Integer id,
		@Valid @RequestBody CommentRequest request) {

		Comment updated = commentService.updateComment(id, request);
		return ResponseEntity.ok(
			CustomResponse.successOf(updated, "Comment " + id + " updated successfully")
		);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteComment(@PathVariable Integer id) {
		String message = commentService.deleteComment(id);
		return ResponseEntity.ok(CustomResponse.successMessage(message));
	}
}
