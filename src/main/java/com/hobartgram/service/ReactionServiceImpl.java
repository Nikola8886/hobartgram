package com.hobartgram.service;

import com.hobartgram.dto.ReactionRequest;
import com.hobartgram.dto.ReactionSummary;
import com.hobartgram.entity.*;
import com.hobartgram.entity.Comment;
import com.hobartgram.entity.Post;
import com.hobartgram.entity.Reaction;
import com.hobartgram.entity.User;
import com.hobartgram.enums.ReactionTargetType;
import com.hobartgram.repository.ReactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.function.Supplier;

@Service
public class ReactionServiceImpl implements ReactionService {

	private final ReactionRepository reactionRepository;
	private final UserService userService;
	private final PostService postService;
	private final CommentService commentService;

	public ReactionServiceImpl(ReactionRepository reactionRepository, UserService userService, PostService postService, CommentService commentService) {
		this.reactionRepository = reactionRepository;
		this.userService = userService;
		this.postService = postService;
		this.commentService = commentService;
	}

	@Override
	public void react(ReactionTargetType targetType, Integer id, ReactionRequest reactionRequest) {
		User user = userService.getCurrentAuthenticatedUser();
		switch (targetType) {
			case POST -> {
				Post post = postService.getPostById(id);
				handleReaction(
					reactionRequest,
					() -> reactionRepository.findByUserAndPost(user, post),
					() -> new Reaction(reactionRequest.getReactionType(), user, post),
					targetType.getDisplayName()
				);
			}
			case COMMENT -> {
				Comment comment = commentService.getCommentById(id);
				handleReaction(
					reactionRequest,
					() -> reactionRepository.findByUserAndComment(user, comment),
					() -> new Reaction(reactionRequest.getReactionType(), user, comment),
					targetType.getDisplayName()
				);
			}
			default -> throw new IllegalArgumentException("Unsupported target type");
		}
	}

	@Override
	public void unreact(ReactionTargetType targetType, Integer id) {
		User user = userService.getCurrentAuthenticatedUser();
		switch (targetType) {
			case POST -> {
				Post post = postService.getPostById(id);
				Reaction reaction = reactionRepository.findByUserAndPost(user, post)
					.orElseThrow(() -> new IllegalArgumentException("You did not react on this post"));

				reactionRepository.delete(reaction);
			}
			case COMMENT -> {
				Comment comment = commentService.getCommentById(id);
				Reaction reaction = reactionRepository.findByUserAndComment(user, comment)
					.orElseThrow(() -> new IllegalArgumentException("You did not react on this comment"));

				reactionRepository.delete(reaction);
			}
			default -> throw new IllegalArgumentException("Unsupported target type");
		}
	}

	@Override
	public int getNumberOfPostReactions(Integer postId) {
		return reactionRepository.countByPostId(postId);
	}

	@Override
	public int getNumberOfCommentReactions(Integer commentId) {
		return reactionRepository.countByCommentId(commentId);
	}

	@Override
	public Page<ReactionSummary> getPostReactions(Integer postId, Pageable pageable) {
		return reactionRepository.findByPostId(postId, pageable)
			.map(reaction -> new ReactionSummary(
				reaction.getReactionType(),
				reaction.getUser().getUsername()
			));
	}

	@Override
	public Page<ReactionSummary> getCommentReactions(Integer commentId, Pageable pageable) {
		return reactionRepository.findByCommentId(commentId, pageable)
			.map(reaction -> new ReactionSummary(
				reaction.getReactionType(),
				reaction.getUser().getUsername()
			));
	}

	private boolean checkAndUpdateIfReactionExists(ReactionRequest reactionRequest, Reaction reaction) {
		if (reaction.getReactionType() == reactionRequest.getReactionType())
			return false;
		else {                                                                                        // if the user changes the type of reaction
			reaction.setReactionType(reactionRequest.getReactionType());
			reactionRepository.save(reaction);
			return true;
		}
	}

	private void handleReaction(
		ReactionRequest reactionRequest,
		Supplier<Optional<Reaction>> findExistingReaction,
		Supplier<Reaction> createNewReaction,
		String targetTypeString
	) {
		Optional<Reaction> existing = findExistingReaction.get();
		if (existing.isPresent()) {
			if (!checkAndUpdateIfReactionExists(reactionRequest, existing.get()))
				throw new IllegalArgumentException("You already reacted like this on this " + targetTypeString);
		} else {
			reactionRepository.save(createNewReaction.get());
		}
	}
}
