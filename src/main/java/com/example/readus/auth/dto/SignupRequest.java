package com.example.readus.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignupRequest {

	@NotBlank(message = "아이디를 입력해주세요.")
	private String username;

	@NotBlank(message = "사용하실 비밀번호를 입력해주세요.")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z])(?=.*[!@#$%^&]).{8,}$"
		, message = "대소문자, 숫자, 특수문자(!,@,#,$,%,^,&)를 포함한 8자리 이상으로 입력해주세요.")
	private String password;

	@Email(message = "이메일 양식에 맞지 않습니다.")
	@NotBlank(message = "이메일 입력을 입력해주세요.")
	private String email;

}
