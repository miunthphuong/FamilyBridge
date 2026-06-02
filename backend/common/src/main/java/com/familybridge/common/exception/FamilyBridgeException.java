package com.familybridge.common.exception;

/**
 * Base exception for FamilyBridge application.
 */
public class FamilyBridgeException extends RuntimeException {
    private int statusCode;

    public FamilyBridgeException(String message) {
        super(message);
        this.statusCode = 500;
    }

    public FamilyBridgeException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public FamilyBridgeException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 500;
    }

    public FamilyBridgeException(String message, int statusCode, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
