package com.hobartgram.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hobartgram.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByUsername(String name);

	Optional<User> findByEmail(String email);
}
