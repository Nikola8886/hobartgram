package com.ey.esp.dto;

import com.ey.esp.entity.ReactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ReactionRequest {

	@NotBlank
	@Pattern(regexp = "LIKE|LOVE|HAHA|WOW|SAD|ANGRY", message = "Invalid reaction type")
	private ReactionType reactionType;

	public ReactionType getReactionType() {
		return reactionType;
	}

	public void setReactionType(ReactionType reactionType) {
		this.reactionType = reactionType;
	}
}
