package com.example.readus.domain.user.exception;

import com.example.readus.domain.user.enums.UserErrorCode;

public class InvalidUserRoleException extends UserException {
	public InvalidUserRoleException() {
		super(UserErrorCode.INVALID_ROLE);
	}
}
