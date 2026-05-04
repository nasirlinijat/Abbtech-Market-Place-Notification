package com.abbtech.notification.dto;

import com.abbtech.notification.model.enums.NotificationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RequestNotificationDto(
        @NotNull @Positive Long userId,
        @NotBlank String message,
        NotificationStatus status
) {
}
