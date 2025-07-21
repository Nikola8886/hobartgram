package com.ey.esp.repository;

import com.ey.esp.entity.Comment;
import com.ey.esp.entity.Post;
import com.ey.esp.entity.Reaction;
import com.ey.esp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {

	Optional<Reaction> findByUserAndPost(User user, Post post);

	Optional<Reaction> findByUserAndComment(User user, Comment comment);
}
