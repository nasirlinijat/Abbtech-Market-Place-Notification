package com.abbtech.notification.common.exception;

public interface BaseErrorService {

    String getMessage();

    int getHttpStatus();

    String getErrorCode();
}
