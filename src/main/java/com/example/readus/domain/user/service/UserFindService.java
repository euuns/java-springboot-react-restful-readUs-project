package com.example.readus.domain.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.example.readus.domain.user.entity.User;
import com.example.readus.domain.user.exception.InvalidUserException;
import com.example.readus.domain.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
@RequiredArgsConstructor
public class UserFindService {

	private final UserRepository userRepository;

	public boolean existsUsername(String username) {
		return userRepository.existsUsersByUsername(username);
	}

	public boolean existsEmail(String email) {
		return userRepository.existsUsersByEmail(email);
	}

	public User findUsername(String username) {
		return userRepository.findByUsername(username).orElseThrow(InvalidUserException::new);
	}
}