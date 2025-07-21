package com.ey.esp.service;

import com.ey.esp.dto.ReactionRequest;
import com.ey.esp.dto.ReactionSummary;
import com.ey.esp.entity.Comment;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.Reaction;
import com.ey.esp.enums.ReactionTargetType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReactionService {

	void react(ReactionTargetType targetType, Integer id, ReactionRequest reactionRequest);

	void unreact(ReactionTargetType targetType, Integer id);

	int getNumberOfPostReactions(Integer postId);

	int getNumberOfCommentReactions(Integer commentId);

	Page<ReactionSummary> getPostReactions(Integer postId, Pageable pageable);

	Page<ReactionSummary> getCommentReactions(Integer commentId, Pageable pageable);
}
