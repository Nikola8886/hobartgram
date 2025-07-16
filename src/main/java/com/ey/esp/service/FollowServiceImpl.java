package com.ey.esp.service;

import com.ey.esp.entity.Follow;
import com.ey.esp.entity.User;
import com.ey.esp.repository.FollowRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FollowServiceImpl implements FollowService {

	private final UserService userService;
	private final FollowRepository followRepository;

	@Autowired
	public FollowServiceImpl(UserService userService, FollowRepository followRepository) {
		this.userService = userService;
		this.followRepository = followRepository;
	}

	@Override
	public boolean followUser(String usernameToFollow) {
		Optional<User> optionalFollowing = userService.getUserByUsername(usernameToFollow);
		if (optionalFollowing.isEmpty())
			return false;

		User follower = userService.getCurrentAuthenticatedUser()
			.orElseThrow(() -> new EntityNotFoundException("Internal error, try logging in again"));		// user gets logged out in the middle of the request
		User following = optionalFollowing.get();
		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot follow yourself");

		if (followRepository.findByFollowerAndFollowing(follower, following).isPresent())
			throw new IllegalArgumentException("You are already following this user");
		followRepository.save(new Follow(follower, following));
		return true;
	}

	@Override
	public boolean unfollowUser(String usernameToUnfollow) {
		Optional<User> optionalFollowing = userService.getUserByUsername(usernameToUnfollow);
		if (optionalFollowing.isEmpty())
			return false;

		User follower = userService.getCurrentAuthenticatedUser()
			.orElseThrow(() -> new EntityNotFoundException("Internal error, try logging in again"));		// user gets logged out in the middle of the request
		User following = optionalFollowing.get();
		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot unfollow yourself");

		Optional<Follow> optionalFollow = followRepository.findByFollowerAndFollowing(follower, following);
		if (optionalFollow.isEmpty())
			throw new IllegalArgumentException("You are not following this user");
		followRepository.delete(optionalFollow.get());
		return true;
	}
}
