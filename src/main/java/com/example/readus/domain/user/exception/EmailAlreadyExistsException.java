package com.example.readus.domain.user.exception;

import com.example.readus.domain.user.enums.UserErrorCode;

public class EmailAlreadyExistsException extends UserException {
	public EmailAlreadyExistsException() {
		super(UserErrorCode.ALREADY_EMAIL);
	}
}
