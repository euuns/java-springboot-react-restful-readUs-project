package com.example.readus.domain.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.readus.domain.user.entity.User;
import com.example.readus.domain.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = false, rollbackFor = Exception.class)
public class UserWriteService {

	private final UserRepository userRepository;

	public User save(User user) {
		return userRepository.save(user);
	}
}
