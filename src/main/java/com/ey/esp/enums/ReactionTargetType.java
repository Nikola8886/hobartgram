package com.ey.esp.enums;

public enum ReactionTargetType {
	POST,
	COMMENT;

	public String getDisplayName() {
		return this.name().toLowerCase();
	}
}
