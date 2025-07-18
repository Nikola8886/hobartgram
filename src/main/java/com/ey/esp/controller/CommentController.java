package com.ey.esp.controller;

import com.ey.esp.dto.CommentRequest;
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

	@GetMapping
	public ResponseEntity<Page<CommentRequest>> getCurrentUserComments(@PageableDefault(size = 10) Pageable pageable) {
		return ResponseEntity.ok(commentService.getAllCommentsFromPost(pageable));
	}

	@PostMapping
	public ResponseEntity<Comment> createComment(@Valid @RequestBody CommentRequest request) {
		return new ResponseEntity<>(commentService.createComment(request), HttpStatus.CREATED);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<Comment> updateComment(@PathVariable Integer id, @Valid @RequestBody CommentRequest request) {
		return ResponseEntity.ok(commentService.updateComment(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteComment(@PathVariable Integer id) {
		return ResponseEntity.ok(commentService.deleteComment(id));
	}
}
