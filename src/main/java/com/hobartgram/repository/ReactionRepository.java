package com.hobartgram.repository;

import com.hobartgram.entity.Comment;
import com.hobartgram.entity.Post;
import com.hobartgram.entity.Reaction;
import com.hobartgram.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReactionRepository extends JpaRepository<Reaction, Long> {

	Optional<Reaction> findByUserAndPost(User user, Post post);

	Optional<Reaction> findByUserAndComment(User user, Comment comment);

	Integer countByPostId(Integer postId);

	Integer countByCommentId(Integer commentId);

	Page<Reaction> findByPostId(Integer postId, Pageable pageable);

	Page<Reaction> findByCommentId(Integer commentId, Pageable pageable);
}
