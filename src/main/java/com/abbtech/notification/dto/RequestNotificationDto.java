package com.abbtech.notification.dto;

import com.abbtech.notification.model.enums.NotificationStatus;
import jakarta.validation.constraints.NotBlank;

public record RequestNotificationDto(
        @NotBlank String userId,
        @NotBlank String message,
        NotificationStatus status
) {
}
