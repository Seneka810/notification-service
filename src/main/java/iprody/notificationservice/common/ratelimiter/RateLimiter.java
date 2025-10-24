package iprody.notificationservice.common.ratelimiter;

import iprody.notificationservice.common.event.model.NotificationCreateEvent;

public interface RateLimiter {
    /**
     * Tries to consume a token for the topic.
     * Returns true if allowed, false if rate-limited.
     */
    boolean checkTokenAvailability(NotificationCreateEvent.Topic topic);
}
