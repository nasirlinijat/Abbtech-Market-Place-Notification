package com.abbtech.notification.dto;

import com.abbtech.notification.model.enums.NotificationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RequestNotificationDto(
        @NotNull String userId,
        @NotBlank String message,
        NotificationStatus status
) {
}
