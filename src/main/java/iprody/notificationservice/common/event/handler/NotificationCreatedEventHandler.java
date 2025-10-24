package iprody.notificationservice.common.event.handler;

import iprody.notificationservice.common.event.model.NotificationCreateEvent;
import iprody.notificationservice.common.ratelimiter.TaskRateLimiterFilter;
import iprody.notificationservice.domain.notification.NotificationChannel;
import iprody.notificationservice.domain.subscriber.service.SubscriberService;
import iprody.notificationservice.domain.task.entity.Task;
import iprody.notificationservice.domain.task.service.TaskService;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@KafkaListener(topics = "notification-created-events-topic")
public class NotificationCreatedEventHandler {

    private final SubscriberService subscriberService;
    private final TaskRateLimiterFilter taskRateLimiterFilter;
    private final TaskService taskService;

    public NotificationCreatedEventHandler(
            final SubscriberService subscriberService,
            final TaskRateLimiterFilter taskRateLimiterFilter,
            final TaskService taskService) {
        this.subscriberService = subscriberService;
        this.taskRateLimiterFilter = taskRateLimiterFilter;
        this.taskService = taskService;
    }

    @KafkaHandler
    public void handleNotificationCreated(
            @Payload final NotificationCreateEvent notificationCreateEvent,
            @Headers final Map<String, Object> headers) {

        List<NotificationCreateEvent.Event> events =
                notificationCreateEvent.event();

        Map<NotificationChannel.ChannelName, List<Task>> tasksByChannel =
                notificationCreateEvent.memberIds().stream()
                        .map(subscriberService::getSubscriberByUserId)
                        .filter(taskService::hasChannels)
                        .flatMap(subscriber ->
                                taskService.buildChannelTaskEntries(
                                        subscriber, events))
                        .collect(taskService.groupingTasksByChannel());

        Map<NotificationChannel.ChannelName, List<Task>> filteredTasks =
                taskRateLimiterFilter.filterByRateLimit(tasksByChannel);
//         sendTasks(filteredTasks);
    }
}
