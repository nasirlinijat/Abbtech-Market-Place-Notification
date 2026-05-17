package com.abbtech.notification.common.exception;

public class NotificationException extends BaseException {

    private static final long serialVersionUID = 1L;

    public NotificationException(BaseErrorService baseErrorService, Throwable throwable, Object... args) {
        super(baseErrorService, throwable, args);
    }

    public NotificationException(BaseErrorService baseErrorService, Object... args) {
        super(baseErrorService, args);
    }
}
