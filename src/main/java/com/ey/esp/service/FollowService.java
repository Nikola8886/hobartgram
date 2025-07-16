package com.ey.esp.service;

public interface FollowService {

	boolean followUser(String username);

	boolean unfollowUser(String username);
}
