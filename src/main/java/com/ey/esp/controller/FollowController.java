package com.ey.esp.controller;

import com.ey.esp.service.FollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FollowController {

	private final FollowService followService;

	@Autowired
	public FollowController(FollowService followService) { this.followService = followService; }

	@PostMapping("/follow/{usernameToFollow}")
	public ResponseEntity<String> followUser(@PathVariable String usernameToFollow) {
		if (followService.followUser(usernameToFollow))
			return ResponseEntity.ok("Successfully followed user " + usernameToFollow);
		else
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body("Could not find user " + usernameToFollow);
	}

	@PostMapping("/unfollow/{usernameToUnfollow}")
	public ResponseEntity<String> unfollowUser(@PathVariable String usernameToUnfollow) {
		if (followService.unfollowUser(usernameToUnfollow))
			return ResponseEntity.ok("Successfully unfollowed user " + usernameToUnfollow);
		else
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body("Could not find user " + usernameToUnfollow);
	}
}
