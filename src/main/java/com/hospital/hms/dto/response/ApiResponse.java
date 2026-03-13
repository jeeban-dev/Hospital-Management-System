package com.hospital.hms.dto.response;

import java.time.LocalDateTime;

/**
 * Standard API Response Wrapper.
 * 
 * Every API response will be wrapped in this format:
 * {
 *   "success": true/false,
 *   "message": "Operation successful",
 *   "data": { ... actual data ... },
 *   "timestamp": "2024-01-15T10:30:00"
 * }
 * 
 * This is a best practice - it gives a consistent structure to all API responses.
 * 
 * Using Generics <T> means the 'data' field can hold any type of object.
 */
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    // ----- Constructors -----

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    // ----- Static Factory Methods (convenient way to create responses) -----

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message, null);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }

    // ----- Getters and Setters -----

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}