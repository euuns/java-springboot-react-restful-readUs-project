package com.example.readus.auth.exception;

import com.example.readus.domain.user.enums.UserErrorCode;
import com.example.readus.domain.user.exception.UserException;

public class InvalidJwtException extends AuthException {
	public InvalidJwtException() {
		super(AuthErrorCode.INVALID_TOKEN);
	}
}
