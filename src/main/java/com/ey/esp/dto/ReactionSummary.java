package com.ey.esp.dto;

import com.ey.esp.entity.ReactionType;

public class ReactionSummary {

	private ReactionType reactionType;
	private String username;

	public ReactionSummary() {
	}

	public ReactionSummary(ReactionType reactionType, String username) {
		this.reactionType = reactionType;
		this.username = username;
	}

	public ReactionType getReactionType() {
		return reactionType;
	}

	public void setReactionType(ReactionType reactionType) {
		this.reactionType = reactionType;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
