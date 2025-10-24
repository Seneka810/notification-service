package iprody.notificationservice.domain.subscriber.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NotificationChannelDto(
        @NotNull
        ChannelName channel,
        @NotBlank
        String address,
        @NotNull
        Boolean enabled
) {
    public enum ChannelName {
        EMAIL,
        TELEGRAM
    }
}
