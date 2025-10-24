package iprody.notificationservice.domain.subscriber.dto;

import jakarta.validation.constraints.NotNull;

public record TopicSettingsDto(
        /**
         * Type of topic a subscriber is subscribed on.
         * A subscription can be canceled and renewed.
         */
        @NotNull
        Topic topic,
        /**
         * Whether to notify about this topic or not.
         */
        @NotNull
        Boolean enabled
) {
    /**
     * Topic types:
     * - SIGNIFICANT: Significant events that a subscriber should not lose.
     * - MARKETING_CAMPAIGN: Events related to particular marketing campaigns;
     * can be significant but shouldn't overwhelm the subscriber.
     */
    public enum Topic {
        SIGNIFICANT,
        MARKETING_CAMPAIGN
    }
}
