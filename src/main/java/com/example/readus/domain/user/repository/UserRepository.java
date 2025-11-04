package com.example.readus.domain.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.readus.domain.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	boolean existsUsersByUsername(String username);

	boolean existsUsersByEmail(String email);

	Optional<User> findByUsername(String username);
}
