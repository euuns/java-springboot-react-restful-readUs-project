package com.example.readus.domain.user.exception;

import com.example.readus.domain.user.enums.UserErrorCode;

public class InvalidPasswordException extends UserException {
	public InvalidPasswordException() {
		super(UserErrorCode.INVALID_PASSWORD);
	}
}
