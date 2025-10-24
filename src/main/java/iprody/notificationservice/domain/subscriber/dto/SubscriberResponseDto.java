package iprody.notificationservice.domain.subscriber.dto;

public record SubscriberResponseDto(
        String firstName,
        String middleName,
        String lastName,
        SubscriberSettingsResponseDto settings
) {
}
