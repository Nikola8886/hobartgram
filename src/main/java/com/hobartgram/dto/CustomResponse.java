package com.hobartgram.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class CustomResponse<T> {
	private T response;                                                    // structured data the frontend uses
	private String message;
	private HttpStatus status;
	private LocalDateTime timestamp = LocalDateTime.now();

	public CustomResponse() {
	}

	public CustomResponse(T response, HttpStatus status, String message) {
		this.response = response;
		this.status = status;
		this.message = message;
	}

	public T getResponse() {
		return response;
	}

	public void setResponse(T response) {
		this.response = response;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * Creates a success response with the provided payload, message and HTTP OK status
	 *
	 * @param <T>      Type of the response payload
	 * @param response Response payload
	 * @param message  Readable description of the result
	 * @return CustomResponse instance with the provided payload, message and Http OK
	 */
	public static <T> CustomResponse<T> successOf(T response, String message) {
		CustomResponse<T> customResponse = new CustomResponse<>();
		customResponse.setResponse(response);
		customResponse.setMessage(message);
		customResponse.setStatus(HttpStatus.OK);
		return customResponse;
	}

	/**
	 * Creates a success response with the provided payload, message and Http status
	 *
	 * @param <T>      Type of the response payload
	 * @param response Response payload
	 * @param message  Readable description of the result
	 * @param status   Http status of the request
	 * @return CustomResponse instance with the provided payload, message and Https status
	 */
	public static <T> CustomResponse<T> successOf(T response, String message, HttpStatus status) {
		CustomResponse<T> customResponse = new CustomResponse<>();
		customResponse.setResponse(response);
		customResponse.setMessage(message);
		customResponse.setStatus(status);
		return customResponse;
	}

	/**
	 * Creates a success response with a message and Http OK status
	 *
	 * @param message Readable description of the result
	 * @return Void CustomResponse instance with a message and HTTP OK
	 */
	public static CustomResponse<Void> successMessage(String message) {
		CustomResponse<Void> customResponse = new CustomResponse<>();
		customResponse.setResponse(null);
		customResponse.setMessage(message);
		customResponse.setStatus(HttpStatus.OK);
		return customResponse;
	}

	/**
	 * Creates an error response with the provided message and Http status
	 *
	 * @param message Readable description of the result
	 * @param status  Http status of the request
	 * @return Void CustomResponse instance with the provided message and Https status
	 */
	public static CustomResponse<Void> errorOf(String message, HttpStatus status) {
		CustomResponse<Void> customResponse = new CustomResponse<>();
		customResponse.setMessage(message);
		customResponse.setResponse(null);
		customResponse.setStatus(status);
		return customResponse;
	}
}
