package com.example.readus.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.readus.auth.dto.LoginRequest;
import com.example.readus.auth.dto.SignupRequest;
import com.example.readus.auth.dto.SignupResponse;
import com.example.readus.auth.service.AuthService;
import com.example.readus.domain.common.dto.ResponseDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/v1/auth/signup")
	public ResponseDto<SignupResponse> signup(@Valid @RequestBody SignupRequest requestDto) {
		return ResponseDto.success(
			authService.signup(requestDto.getUsername(), requestDto.getEmail(), requestDto.getPassword()));
	}

	@PostMapping("/v1/auth/login")
	public ResponseDto<Void> login(@Valid @RequestBody LoginRequest requestDto) {
		authService.login(requestDto.getUsername(), requestDto.getPassword());
		return ResponseDto.success(null);
	}
}
