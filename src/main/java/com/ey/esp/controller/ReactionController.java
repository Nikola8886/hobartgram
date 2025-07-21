package com.ey.esp.controller;

import com.ey.esp.dto.CustomResponse;
import com.ey.esp.dto.ReactionRequest;
import com.ey.esp.enums.ReactionTargetType;
import com.ey.esp.service.ReactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ReactionController {

	private final ReactionService reactionService;

	public ReactionController(ReactionService reactionService) {
		this.reactionService = reactionService;
	}

	@PostMapping("/post/{postId}/reaction")
	public ResponseEntity<CustomResponse<Void>> reactToPost(@Valid @PathVariable Integer postId, @RequestBody ReactionRequest reactionRequest) {
		reactionService.react(ReactionTargetType.POST, postId, reactionRequest);
		return ResponseEntity.ok(CustomResponse.successMessage("Reacted successfully on post " + postId));
	}

	@PostMapping("/comment/{commentId}/reaction")
	public ResponseEntity<CustomResponse<Void>> reactToComment(@Valid @PathVariable Integer commentId, @RequestBody ReactionRequest reactionRequest) {
		reactionService.react(ReactionTargetType.COMMENT, commentId, reactionRequest);
		return ResponseEntity.ok(CustomResponse.successMessage("Reacted successfully on comment " + commentId));
	}

	@DeleteMapping("/post/{postId}/reaction")
	public ResponseEntity<CustomResponse<Void>> unreactToPost(@PathVariable Integer postId) {
		reactionService.unreact(ReactionTargetType.POST, postId);
		return ResponseEntity.ok(CustomResponse.successMessage("Unreacted successfully on post " + postId));
	}

	@DeleteMapping("/comment/{commentId}/reaction")
	public ResponseEntity<CustomResponse<Void>> unreactToComment(@PathVariable Integer commentId) {
		reactionService.unreact(ReactionTargetType.COMMENT, commentId);
		return ResponseEntity.ok(CustomResponse.successMessage("Unreacted successfully on comment " + commentId));
	}
}
