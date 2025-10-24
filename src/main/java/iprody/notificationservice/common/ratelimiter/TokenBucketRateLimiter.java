package iprody.notificationservice.common.ratelimiter;

import iprody.notificationservice.common.event.model.NotificationCreateEvent;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.EnumMap;
import java.util.Map;

@Component
public class TokenBucketRateLimiter implements RateLimiter {
    private static final Duration ONE_MINUTE = Duration.ofMinutes(1);
    private static final int SIGNIFICANT_TOPIC_CAPACITY = 300;
    private static final int MARKETING_CAMPAIGN_TOPIC_CAPACITY = 100;
    private static final int REFILL_TOPIC_CAPACITY = 1;

    private static final class Bucket {
        private final double capacity;
        private final double refillPerMinute;
        private double tokens;
        private Instant lastRefill;

        private Bucket(final double capacity, final double refillPerMinute) {
            this.capacity = capacity;
            this.refillPerMinute = refillPerMinute;
            this.tokens = capacity;
            this.lastRefill = Instant.now();
        }

        synchronized boolean isTokenAvailable() {
            refill();
            if (tokens >= 1.0) {
                tokens -= 1.0;
                return true;
            }
            return false;
        }

        private void refill() {
            Instant now = Instant.now();
            double minutesSinceLast =
                    (double) Duration.between(lastRefill, now).toMillis()
                    / ONE_MINUTE.toMillis();
            if (minutesSinceLast <= 0) {
                return;
            }
            double toAdd = minutesSinceLast * refillPerMinute;
            tokens = Math.min(capacity, tokens + toAdd);
            lastRefill = now;
        }
    }

    private final Map<NotificationCreateEvent.Topic, Bucket> buckets =
            new EnumMap<>(
                    NotificationCreateEvent.Topic.class);

    public TokenBucketRateLimiter() {
        // Configure per-topic buckets
        buckets.put(NotificationCreateEvent.Topic.SIGNIFICANT,
                new Bucket(SIGNIFICANT_TOPIC_CAPACITY,
                        REFILL_TOPIC_CAPACITY));
        buckets.put(NotificationCreateEvent.Topic.MARKETING_CAMPAIGN,
                new Bucket(MARKETING_CAMPAIGN_TOPIC_CAPACITY,
                        REFILL_TOPIC_CAPACITY));
    }

    @Override
    public boolean checkTokenAvailability(
            final NotificationCreateEvent.Topic topic) {
        Bucket bucket = buckets.get(topic);
        if (bucket == null) {
            return true;
        }
        return bucket.isTokenAvailable();
    }

}
