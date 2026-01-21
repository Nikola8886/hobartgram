package com.hobartgram.enums;

public enum ReactionTargetType {
	POST,
	COMMENT;

	public String getDisplayName() {
		return this.name().toLowerCase();
	}
}
