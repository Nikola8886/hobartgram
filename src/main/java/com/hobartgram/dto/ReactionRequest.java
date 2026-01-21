package com.hobartgram.dto;

import com.hobartgram.entity.ReactionType;
import jakarta.validation.constraints.NotNull;

public class ReactionRequest {

	@NotNull
	private ReactionType reactionType;

	public ReactionType getReactionType() {
		return reactionType;
	}

	public void setReactionType(ReactionType reactionType) {
		this.reactionType = reactionType;
	}
}
