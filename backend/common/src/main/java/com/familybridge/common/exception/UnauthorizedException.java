package com.familybridge.common.exception;

/**
 * Exception thrown when user lacks required permission or authorization.
 */
public class UnauthorizedException extends FamilyBridgeException {
    public UnauthorizedException(String message) {
        super(message, 401);
    }

    public UnauthorizedException() {
        super("Unauthorized access", 401);
    }
}
