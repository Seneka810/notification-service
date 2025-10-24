package iprody.notificationservice.domain.subscriber.service;

import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.entity.Subscriber;

import java.util.UUID;

public interface SubscriberService {
    Subscriber addSubscriber(SubscriberRequestDto subscriber);

    Subscriber updateSettings(UUID id, SubscriberRequestDto subscriber);

    Subscriber getSubscriberByUserId(UUID id);
}
