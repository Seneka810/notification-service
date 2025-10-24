package iprody.notificationservice.domain.subscriber.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record SubscriberSettingsRequestDto(
        @NotEmpty
        @Valid
        List<NotificationChannelDto> channels,
        @NotNull
        List<TopicSettingsDto> topics
) {
}
