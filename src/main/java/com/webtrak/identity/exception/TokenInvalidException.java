package com.webtrak.identity.exception;

public class TokenInvalidException extends RuntimeException {
    public TokenInvalidException() {
        super("Invalid or expired token");
    }
}
