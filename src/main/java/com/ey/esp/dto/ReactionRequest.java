package com.ey.esp.dto;

import com.ey.esp.entity.ReactionType;
import jakarta.validation.constraints.NotBlank;

public class ReactionRequest {

	@NotBlank
	private ReactionType reactionType;

	public ReactionType getReactionType() {
		return reactionType;
	}

	public void setReactionType(ReactionType reactionType) {
		this.reactionType = reactionType;
	}
}
