package com.abbtech.notification.common.exception;

public enum NotificationErrorEnum implements BaseErrorService {

    NOTIFICATION_NOT_FOUND("NOTIFICATION_NOT_FOUND-ERROR-0001", "NOTIFICATION_NOT_FOUND", 404);

    final String message;
    final int httpStatus;
    final String errorCode;

    NotificationErrorEnum(String errorCode, String message, int httpStatus) {
        this.errorCode = errorCode;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public int getHttpStatus() {
        return httpStatus;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }
}
