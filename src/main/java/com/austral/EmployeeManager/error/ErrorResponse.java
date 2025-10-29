package com.austral.EmployeeManager.error;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Standard error response format for API errors")
public class ErrorResponse {
	
	@Schema(description = "HTTP status code", example = "404")
	private int status;
	
	@Schema(description = "Error message describing what went wrong", example = "Employee not found with code: abc123")
	private String message;
	
	@Schema(description = "Timestamp when the error occurred (Unix timestamp)", example = "1698765432123")
	private long timestamp;

	public ErrorResponse(int status, String message) {
		this.status = status;
		this.message = message;
		this.timestamp = System.currentTimeMillis();
	}
	
	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}
}
