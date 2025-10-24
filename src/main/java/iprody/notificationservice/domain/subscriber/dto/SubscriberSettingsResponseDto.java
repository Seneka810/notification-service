package iprody.notificationservice.domain.subscriber.dto;

import java.util.List;

public record SubscriberSettingsResponseDto(
        List<NotificationChannelDto> channels,
        List<TopicSettingsDto> topics
) {
}
