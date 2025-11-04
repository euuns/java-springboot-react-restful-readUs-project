package com.example.readus.domain.user.exception;

import com.example.readus.domain.user.enums.UserErrorCode;

public class InvalidUserException extends UserException {
	public InvalidUserException() {
		super(UserErrorCode.INVALID_USER);
	}
}
