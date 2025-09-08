package tech.facbrito.magalums.controller.dto;

import tech.facbrito.magalums.entity.Channel;
import tech.facbrito.magalums.entity.Notification;
import tech.facbrito.magalums.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDto(
        LocalDateTime dateTime,
        String destination,
        String message,
        Channel.Values channel
) {
    public Notification toNotification() {
        return new Notification(
                dateTime,
                destination,
                message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus()
        );
    }
}
