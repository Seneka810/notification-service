package iprody.notificationservice.domain.subscriber.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SubscriberRequestDto(
        @NotBlank
        UUID userId,
        @NotBlank
        String firstName,
        @NotBlank
        String middleName,
        @NotBlank
        String lastName,
        @NotNull
        SubscriberSettingsRequestDto settings
) {
}
