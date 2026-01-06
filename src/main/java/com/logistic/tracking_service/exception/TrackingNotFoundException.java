package com.logistic.tracking_service.exception;

public class TrackingNotFoundException extends RuntimeException {

    public TrackingNotFoundException(String message) {
        super(message);
    }

    public TrackingNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}