package com.ey.esp.controller;

import com.ey.esp.entity.User;
import com.ey.esp.service.FollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FollowController {

	private final FollowService followService;

	@Autowired
	public FollowController(FollowService followService) { this.followService = followService; }

	@PostMapping("/follow/{usernameToFollow}")
	public ResponseEntity<String> followUser(@PathVariable String usernameToFollow) {
		followService.followUser(usernameToFollow);
		return ResponseEntity.ok("Successfully followed user " + usernameToFollow);
	}

	@DeleteMapping("/unfollow/{usernameToUnfollow}")
	public ResponseEntity<String> unfollowUser(@PathVariable String usernameToUnfollow) {
		followService.unfollowUser(usernameToUnfollow);
		return ResponseEntity.ok("Successfully unfollowed user " + usernameToUnfollow);
	}

	@GetMapping("/{username}/followers")
	public ResponseEntity<Page<User>> getUserFollowers(@PathVariable String username, @PageableDefault(size = 15)  Pageable pageable) {
		return ResponseEntity.ok(followService.getUserFollowers(username, pageable));
	}

	@GetMapping("/{username}/following")
	public ResponseEntity<Page<User>> getUserFollowing(@PathVariable String username, @PageableDefault(size = 15)  Pageable pageable) {
		return ResponseEntity.ok(followService.getUserFollowing(username, pageable));
	}
}
