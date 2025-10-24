package iprody.notificationservice.common.ratelimiter;

import iprody.notificationservice.common.event.model.NotificationCreateEvent;
import iprody.notificationservice.domain.notification.NotificationChannel;
import iprody.notificationservice.domain.task.entity.Task;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class TaskRateLimiterFilter {
    private final RateLimiter rateLimiter;

    public TaskRateLimiterFilter(final RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    /**
     * Filters tasks per channel by applying the topic rate limiter.
     * Only tasks that pass the limiter remain in the returned map.
     */
    public Map<NotificationChannel.ChannelName, List<Task>> filterByRateLimit(
            final Map<NotificationChannel.ChannelName,
                    List<Task>> tasksByChannel) {

        Map<NotificationChannel.ChannelName, List<Task>> rateLimitedTasks =
                new EnumMap<>(
                        NotificationChannel.ChannelName.class);

        tasksByChannel.forEach((channel, tasks) -> {
            List<Task> filteredTasks = tasks.stream()
                    .filter(task -> {
                        NotificationCreateEvent.Topic topic = task.getTopic();
                        return topic == null
                               || rateLimiter.checkTokenAvailability(topic);
                    })
                    .toList();

            if (!filteredTasks.isEmpty()) {
                rateLimitedTasks.put(channel, filteredTasks);
            }
        });

        return rateLimitedTasks;
    }

}
