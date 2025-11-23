package com.tka.utility;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {

    // Success response with data
    public static ResponseEntity<ApiResponse> success(Object data, String message) {
        ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.OK.value(), message, data);
        return ResponseEntity.ok(response);
    }

    // Success response without data
    public static ResponseEntity<ApiResponse> success(String message) {
        ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.OK.value(), message, null);
        return ResponseEntity.ok(response);
    }

    // Error response
    public static ResponseEntity<ApiResponse> error(String message, HttpStatus status) {
        ApiResponse response = new ApiResponse(LocalDateTime.now(), status.value(), message, null);
        return new ResponseEntity<>(response, status);
    }
}