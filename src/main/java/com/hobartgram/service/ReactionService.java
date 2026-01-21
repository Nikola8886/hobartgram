package com.hobartgram.service;

import com.hobartgram.dto.ReactionRequest;
import com.hobartgram.dto.ReactionSummary;
import com.hobartgram.enums.ReactionTargetType;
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
