package com.progmasters.exception;

public record ApiError(String errorCode, String error, String details) {
}
