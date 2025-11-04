package com.example.readus.auth.exception;

import com.example.readus.domain.user.enums.UserErrorCode;
import com.example.readus.global.exception.BaseException;


public class AuthException extends BaseException {
	public AuthException(AuthErrorCode errorCode) {
		super(errorCode);
	}
}
