package com.abbtech.notification.controller;

import com.abbtech.notification.dto.RequestNotificationDto;
import com.abbtech.notification.dto.RequestNotificationStatusDto;
import com.abbtech.notification.dto.ResponseNotificationDto;
import com.abbtech.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseNotificationDto create(@Valid @RequestBody RequestNotificationDto request) {
        return notificationService.create(request);
    }

    @GetMapping("/{id}")
    public ResponseNotificationDto getById(@PathVariable Long id) {
        return notificationService.getById(id);
    }

    @GetMapping("/users/{userId}")
    public List<ResponseNotificationDto> getByUserId(@PathVariable Long userId) {
        return notificationService.getByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public ResponseNotificationDto updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody RequestNotificationStatusDto request
    ) {
        return notificationService.updateStatus(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        notificationService.delete(id);
    }
}
