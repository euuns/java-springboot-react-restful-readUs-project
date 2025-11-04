package com.example.readus.global.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.readus.domain.common.dto.ResponseDto;
import com.example.readus.domain.common.dto.ValidResponseDto;

import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<List<ValidResponseDto>> invalidRequestExceptionException(
		MethodArgumentNotValidException ex) {
		List<ValidResponseDto> errors = new ArrayList<>();

		List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
		for (FieldError err : fieldErrors) {
			errors.add(ValidResponseDto.of(err.getField(), err.getDefaultMessage()));
		}

		return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(BaseException.class)
	public ResponseEntity<ResponseDto> handleBaseException(BaseException ex){
		ResponseDto error = ResponseDto.fail(ex.getStatus(), ex.getErrorCode().getClass().getSimpleName(), ex.getMessage());
		return new ResponseEntity<>(error, ex.getStatus());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ResponseDto> handleException(Exception ex){
		ResponseDto error = ResponseDto.fail(HttpStatus.BAD_REQUEST, ex.getClass().getSimpleName(), ex.getMessage());
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}

}

