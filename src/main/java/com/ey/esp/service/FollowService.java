package com.ey.esp.service;

import com.ey.esp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FollowService {

	void followUser(String username);

	void unfollowUser(String username);

	Page<User> getUserFollowers(String username, Pageable pageable);

	Page<User> getUserFollowing(String username, Pageable pageable);
}
