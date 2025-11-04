package com.example.readus.auth.dto;

import java.time.format.DateTimeFormatter;

import com.example.readus.domain.user.entity.User;

import lombok.Builder;
import lombok.Getter;

@Getter
public class SignupResponse {
	private Long id;
	private String username;
	private String email;
	private String createdAt;

	@Builder
	private SignupResponse(Long  id, String email, String username, String createdAt) {
		this.id = id;
		this.username = username;
		this.email = email;
		this.createdAt = createdAt;
	}

	public static SignupResponse from(User user) {
		return SignupResponse.builder()
			.id(user.getId())
			.username(user.getUsername())
			.email(user.getEmail())
			.createdAt(user.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
			.build();
	}
}