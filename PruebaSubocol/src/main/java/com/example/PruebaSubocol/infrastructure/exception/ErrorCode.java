package com.example.PruebaSubocol.infrastructure.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    ORDER_NOT_FOUND("ORD001", "Order not found", HttpStatus.NOT_FOUND),
    INVALID_ORDER_AMOUNT("ORD002", "Invalid order amount", HttpStatus.BAD_REQUEST),
    SQS_PUBLISH_FAILED("ORD005", "Failed to publish to SQS", HttpStatus.INTERNAL_SERVER_ERROR),
    JWT_VALIDATION_FAILED("SEC001", "JWT validation failed", HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

}
