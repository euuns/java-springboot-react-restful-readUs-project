package com.example.readus.auth.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.readus.auth.dto.SignupResponse;
import com.example.readus.auth.util.JwtUtil;
import com.example.readus.domain.user.entity.User;
import com.example.readus.domain.user.exception.EmailAlreadyExistsException;
import com.example.readus.domain.user.exception.InvalidPasswordException;
import com.example.readus.domain.user.exception.InvalidUserException;
import com.example.readus.domain.user.service.UserFindService;
import com.example.readus.domain.user.service.UserWriteService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserWriteService userWriteService;
	private final UserFindService userFindService;

	private final BCryptPasswordEncoder bCryptPasswordEncoder;
	private final HttpServletResponse response;
	private final JwtUtil jwtUtil;

	public SignupResponse signup(String username, String email, String password) {
		if (userFindService.existsUsername(username)) {
			throw new InvalidUserException();
		}

		if (userFindService.existsEmail(email)) {
			throw new EmailAlreadyExistsException();
		}

		String encodePw = bCryptPasswordEncoder.encode(password);
		User newUser = User.of(username, encodePw, email);
		return SignupResponse.from(userWriteService.save(newUser));
	}

	public void login(String username, String password) {

		User user = userFindService.findUsername(username);
		if (!bCryptPasswordEncoder.matches(password, user.getPassword())) {
			throw new InvalidPasswordException();
		}

		String accessToken = jwtUtil.createAccessToken(user.getId(), user.getEmail(), user.getUsername(),
			user.getRole());
		response.setHeader("Authorization", accessToken);
	}
}
