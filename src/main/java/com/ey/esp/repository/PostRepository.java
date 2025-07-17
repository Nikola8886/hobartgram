package com.ey.esp.repository;

import com.ey.esp.entity.Post;
import com.ey.esp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    Page<Post> findByCreatedBy(User user, Pageable pageable);
}
