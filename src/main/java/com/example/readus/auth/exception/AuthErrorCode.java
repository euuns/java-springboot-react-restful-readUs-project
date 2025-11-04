package com.example.readus.auth.exception;

import org.springframework.http.HttpStatus;

import com.example.readus.global.exception.ErrorCode;

public enum AuthErrorCode implements ErrorCode {
	INVALID_TOKEN(HttpStatus.BAD_REQUEST, "유효하지 않은 토큰 입니다.");

	private HttpStatus httpStatus;
	private String message;

	private AuthErrorCode(HttpStatus httpStatus, String message) {
		this.httpStatus = httpStatus;
		this.message = message;
	}

	@Override
	public HttpStatus getHttpStatus() {
		return this.httpStatus;
	}

	@Override
	public String getDefaultMessage() {
		return this.message;
	}
}

