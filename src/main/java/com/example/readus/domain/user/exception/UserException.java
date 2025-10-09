package com.example.readus.domain.user.exception;

import com.example.readus.domain.user.enums.UserErrorCode;
import com.example.readus.global.exception.BaseException;

public class UserException extends BaseException {
	public UserException(UserErrorCode errorCode) {
		super(errorCode);
	}
}
