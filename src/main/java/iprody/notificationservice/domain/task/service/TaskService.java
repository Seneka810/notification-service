package iprody.notificationservice.domain.task.service;

import iprody.notificationservice.common.event.model.NotificationCreateEvent;
import iprody.notificationservice.domain.notification.Notification;
import iprody.notificationservice.domain.notification.NotificationChannel;
import iprody.notificationservice.domain.subscriber.entity.Recipient;
import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import iprody.notificationservice.domain.subscriber.entity.SubscriberSettings;
import iprody.notificationservice.domain.task.entity.Task;

import java.util.AbstractMap;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface TaskService {
    private Task createNotificationTask(
            final Subscriber subscriber,
            final NotificationChannel channel,
            final NotificationCreateEvent.Event event) {
        Notification notification = new Notification();
        notification.setScheduledFor(event.scheduledFor());
        notification.setContent(event.summary());

        Recipient recipient = new Recipient();
        recipient.setFirstName(subscriber.getFirstName());
        recipient.setMiddleName(subscriber.getMiddleName());
        recipient.setLastName(subscriber.getLastName());
        recipient.setAddress(channel.getAddress());

        Task task = new Task();
        task.setNotificationEvent(notification);
        task.setRecipient(recipient);
        return task;
    }

    default boolean hasChannels(final Subscriber subscriber) {
        SubscriberSettings settings = subscriber.getSettings();
        return settings != null
               && settings.getChannels() != null
               && !settings.getChannels().isEmpty();
    }

    default Stream<AbstractMap.SimpleImmutableEntry
            <NotificationChannel.ChannelName, Task>> buildChannelTaskEntries(
            final Subscriber subscriber,
            final List<NotificationCreateEvent.Event> events) {

        return subscriber.getSettings().getChannels().stream()
                .filter(ch -> Boolean.TRUE.equals(ch.getEnabled()))
                .flatMap(ch -> events.stream()
                        .map(evt -> new AbstractMap.SimpleImmutableEntry<>(
                                ch.getChannel(),
                                createNotificationTask(subscriber, ch, evt)
                        )));
    }

    default Collector<AbstractMap.SimpleImmutableEntry
            <NotificationChannel.ChannelName, Task>, ?,
            Map<NotificationChannel.ChannelName, List<Task>>>
    groupingTasksByChannel() {
        return Collectors.groupingBy(
                AbstractMap.SimpleImmutableEntry::getKey,
                () -> new EnumMap<>(NotificationChannel.ChannelName.class),
                Collectors.mapping(AbstractMap.SimpleImmutableEntry::getValue,
                        Collectors.toList())
        );
    }
}
