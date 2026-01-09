package com.company.platform.ICODIP.common;

public enum ErrorCode {
    ACCESS_DENIED("Access denied"),
    USER_NOT_FOUND("User not found"),
    INVALID_REQUEST("Invalid request"),
    INTERNAL_ERROR("Internal server error");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}