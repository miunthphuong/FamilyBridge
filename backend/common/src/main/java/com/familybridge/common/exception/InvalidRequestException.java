package com.familybridge.common.exception;

/**
 * Exception thrown when input validation fails or request is invalid.
 */
public class InvalidRequestException extends FamilyBridgeException {
    public InvalidRequestException(String message) {
        super(message, 400);
    }

    public InvalidRequestException(String field, String reason) {
        super("Invalid request - " + field + ": " + reason, 400);
    }
}
