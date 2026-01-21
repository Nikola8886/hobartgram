package com.hobartgram.service;

import com.hobartgram.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FollowService {

	void followUser(String username);

	void unfollowUser(String username);

	Page<User> getUserFollowers(String username, Pageable pageable);

	Page<User> getUserFollowing(String username, Pageable pageable);
}
