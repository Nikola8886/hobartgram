package com.ey.esp.service;

import com.ey.esp.entity.Follow;
import com.ey.esp.entity.User;
import com.ey.esp.repository.FollowRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
	public void followUser(String usernameToFollow) {
		User following = userService.getUserByUsername(usernameToFollow)
			.orElseThrow(() -> new EntityNotFoundException("Could not find user " + usernameToFollow));
		User follower = userService.getCurrentAuthenticatedUser()
			.orElseThrow(() -> new EntityNotFoundException("Internal error, try logging in again"));		// user gets logged out in the middle of the request

		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot follow yourself");
		if (followRepository.findByFollowerAndFollowing(follower, following).isPresent())
			throw new IllegalArgumentException("You are already following this user");

		followRepository.save(new Follow(follower, following));
	}

	@Override
	public void unfollowUser(String usernameToUnfollow) {
		User following = userService.getUserByUsername(usernameToUnfollow)
			.orElseThrow(() -> new EntityNotFoundException("Could not find user " + usernameToUnfollow));
		User follower = userService.getCurrentAuthenticatedUser()
			.orElseThrow(() -> new EntityNotFoundException("Internal error, try logging in again"));		// user gets logged out in the middle of the request

		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot unfollow yourself");
		Follow newFollow = followRepository.findByFollowerAndFollowing(follower, following)
			.orElseThrow(() -> new IllegalArgumentException("You are not following this user"));

		followRepository.delete(newFollow);
	}

	@Override
	public Page<User> getUserFollowers(String username, Pageable pageable) {
		User user = userService.getUserByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("Could not find user " + username));

		return followRepository.findFollowersForUser(user, pageable);
	}

	@Override
	public Page<User> getUserFollowing(String username, Pageable pageable) {
		User user = userService.getUserByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("Could not find user " + username));

		return followRepository.findFollowingByUser(user, pageable);
	}
}
