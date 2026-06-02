package com.familybridge.common.exception;

/**
 * Exception thrown when user is authenticated but lacks required permissions.
 */
public class ForbiddenException extends FamilyBridgeException {
    public ForbiddenException(String message) {
        super(message, 403);
    }

    public ForbiddenException() {
        super("Access forbidden", 403);
    }
}
