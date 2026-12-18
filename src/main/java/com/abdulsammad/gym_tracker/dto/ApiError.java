package com.abdulsammad.gym_tracker.dto;

import java.time.Instant;

public class ApiError {

    private Instant timestamp;
    private String error;
    private int status;
    private String errorCode;
    private boolean success;
    private String message;
    private String path;

    public ApiError(
            Instant timestamp,
            String error,
            int status,
            String errorCode,
            boolean success,
            String message,
            String path) {

        this.timestamp = timestamp;
        this.error = error;
        this.status = status;
        this.errorCode = errorCode;
        this.success = success;
        this.message = message;
        this.path = path;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getError() {
        return error;
    }

    public int getStatus() {
        return status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }
}