package com.hobartgram.controller;

import com.hobartgram.dto.CustomResponse;
import com.hobartgram.dto.ReactionRequest;
import com.hobartgram.dto.ReactionSummary;
import com.hobartgram.enums.ReactionTargetType;
import com.hobartgram.service.ReactionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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

	@GetMapping("post/{postId}/number-of-reactions")
	public ResponseEntity<CustomResponse<Integer>> getNumberOfPostReactions(@PathVariable Integer postId) {
		Integer num = reactionService.getNumberOfPostReactions(postId);
		return ResponseEntity.ok(CustomResponse.successOf(num, "Number of reactions on post " + postId + ": " + num));
	}

	@GetMapping("comment/{commentId}/number-of-reactions")
	public ResponseEntity<CustomResponse<Integer>> getNumberOfCommentReactions(@PathVariable Integer commentId) {
		Integer num = reactionService.getNumberOfCommentReactions(commentId);
		return ResponseEntity.ok(CustomResponse.successOf(num, "Number of reactions on comment " + commentId + ": " + num));
	}

	@GetMapping("/post/{postId}/all-reactions")
	public ResponseEntity<CustomResponse<Page<ReactionSummary>>> getAllPostReactions(@PathVariable Integer postId, @PageableDefault(size = 20) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(reactionService.getPostReactions(postId, pageable), "Fetched post reactions successfully"));
	}

	@GetMapping("/comment/{commendId}/all-reactions")
	public ResponseEntity<CustomResponse<Page<ReactionSummary>>> getAllCommentReactions(@PathVariable Integer commendId, @PageableDefault(size = 20) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(reactionService.getCommentReactions(commendId, pageable), "Fetched comment reactions successfully"));
	}
}
