package com.hobartgram.security;

import com.hobartgram.dto.CustomResponse;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<CustomResponse<Void>> handleNotFound(EntityNotFoundException ex) {
		return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<CustomResponse<Void>> handleAccessDenied(AccessDeniedException ex) {
		return buildResponse(HttpStatus.FORBIDDEN, ex.getMessage());
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<CustomResponse<Void>> handleBadRequest(IllegalArgumentException ex) {
		return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<CustomResponse<Void>> handleIllegalStateException(IllegalStateException ex) {
		return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<CustomResponse<Void>> handleBadCredentialsException(BadCredentialsException ex) {
		return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<CustomResponse<Void>> handleInvalidEnum(HttpMessageNotReadableException ex) {
		if (ex.getCause() instanceof InvalidFormatException invalidFormat) {
			if (invalidFormat.getTargetType().isEnum()) {
				String message = "Invalid reaction type: " + invalidFormat.getValue() +
					". Allowed values are: " +
					Arrays.toString(invalidFormat.getTargetType().getEnumConstants());

				return ResponseEntity
					.badRequest()
					.body(CustomResponse.errorOf(message, HttpStatus.BAD_REQUEST));
			}
		}

		return ResponseEntity
			.badRequest()
			.body(CustomResponse.errorOf("Malformed request body", HttpStatus.BAD_REQUEST));
	}

	private ResponseEntity<CustomResponse<Void>> buildResponse(HttpStatus status, String message) {
		return ResponseEntity.status(status).body(CustomResponse.errorOf(message, status));
	}
}
