package com.hobartgram.controller;

import com.hobartgram.dto.CustomResponse;
import com.hobartgram.entity.User;
import com.hobartgram.service.FollowService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FollowController {

	private final FollowService followService;

	public FollowController(FollowService followService) {
		this.followService = followService;
	}

	@PostMapping("/follow/{username-to-follow}")
	public ResponseEntity<CustomResponse<Void>> followUser(@PathVariable String usernameToFollow) {
		followService.followUser(usernameToFollow);
		return ResponseEntity.ok(CustomResponse.successMessage("Successfully followed user " + usernameToFollow));
	}

	@DeleteMapping("/unfollow/{username-to-unfollow}")
	public ResponseEntity<CustomResponse<Void>> unfollowUser(@PathVariable String usernameToUnfollow) {
		followService.unfollowUser(usernameToUnfollow);
		return ResponseEntity.ok(CustomResponse.successMessage("Successfully unfollowed user " + usernameToUnfollow));
	}

	@GetMapping("/{username}/followers")
	public ResponseEntity<CustomResponse<Page<User>>> getUserFollowers(@PathVariable String username, @PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(followService.getUserFollowers(username, pageable), "User's followers found"));
	}

	@GetMapping("/{username}/following")
	public ResponseEntity<CustomResponse<Page<User>>> getUserFollowing(@PathVariable String username, @PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(followService.getUserFollowing(username, pageable), "Users the user is following found"));
	}
}
