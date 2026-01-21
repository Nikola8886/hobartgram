package com.hobartgram.service;

import com.hobartgram.entity.Follow;
import com.hobartgram.entity.User;
import com.hobartgram.repository.FollowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
		User following = userService.getUserByUsername(usernameToFollow);
		User follower = userService.getCurrentAuthenticatedUser();

		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot follow yourself");
		if (followRepository.findByFollowerAndFollowing(follower, following).isPresent())
			throw new IllegalArgumentException("You are already following this user");

		followRepository.save(new Follow(follower, following));
	}

	@Override
	public void unfollowUser(String usernameToUnfollow) {
		User following = userService.getUserByUsername(usernameToUnfollow);
		User follower = userService.getCurrentAuthenticatedUser();

		if (follower.getId() != null && follower.getId().equals(following.getId()))
			throw new IllegalArgumentException("You cannot unfollow yourself");
		Follow newFollow = followRepository.findByFollowerAndFollowing(follower, following)
			.orElseThrow(() -> new IllegalArgumentException("You are not following this user"));

		followRepository.delete(newFollow);
	}

	@Override
	public Page<User> getUserFollowers(String username, Pageable pageable) {
		return followRepository.findFollowersForUser(userService.getUserByUsername(username), pageable);
	}

	@Override
	public Page<User> getUserFollowing(String username, Pageable pageable) {
		return followRepository.findFollowingByUser(userService.getUserByUsername(username), pageable);
	}
}
