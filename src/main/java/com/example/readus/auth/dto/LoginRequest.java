package com.example.readus.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginRequest {
	@NotBlank(message = "아이디를 입력 해주세요.")
	private String username;
	@NotBlank(message = "비밀번호를 입력 해주세요.")
	private String password;
}
