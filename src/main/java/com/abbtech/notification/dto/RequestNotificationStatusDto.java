package com.abbtech.notification.dto;

import com.abbtech.notification.model.enums.NotificationStatus;
import jakarta.validation.constraints.NotNull;

public record RequestNotificationStatusDto(@NotNull NotificationStatus status) {
}
