package iprody.notificationservice.domain.subscriber.service;

import iprody.notificationservice.domain.subscriber.common.SubscriberMapper;
import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import iprody.notificationservice.domain.subscriber.repository.SubscriberRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class SubscriberServiceImpl implements SubscriberService {

    private final SubscriberRepository subscriberRepository;
    private final SubscriberMapper subscriberMapper;

    public SubscriberServiceImpl(
            final SubscriberRepository subscriberRepository,
            final SubscriberMapper subscriberMapper) {
        this.subscriberRepository = subscriberRepository;
        this.subscriberMapper = subscriberMapper;
    }

    @Override
    @Transactional
    @CachePut(value = "subscribers", key = "#subscriber.userId")
    public Subscriber addSubscriber(final SubscriberRequestDto subscriber) {
        Subscriber subscriberRecord = subscriberMapper.toEntity(subscriber);
        if (subscriberRecord.getSettings() != null) {
            subscriberRecord.getSettings().setSubscriber(subscriberRecord);
        }
        return subscriberRepository.save(subscriberRecord);
    }

    @Override
    @Transactional
    @CachePut(value = "subscribers", key = "#subscriber.userId")
    public Subscriber updateSettings(final UUID id,
                                     final SubscriberRequestDto subscriber) {

        Subscriber retrievedSubscriber =
                subscriberRepository.findSubscriberById(id).orElseThrow(() ->
                        new EntityNotFoundException("Subscriber not found"));

        subscriberMapper.updateFromDto(subscriber, retrievedSubscriber);

        if (retrievedSubscriber.getSettings() != null) {
            retrievedSubscriber.getSettings()
                    .setSubscriber(retrievedSubscriber);
        }

        return subscriberRepository.save(retrievedSubscriber);
    }

    @Override
    @Cacheable(value = "subscribers", key = "#userId")
    public Subscriber getSubscriberByUserId(final UUID userId) {
        return subscriberRepository.findSubscriberByUserId(userId).orElseThrow(
                () -> new EntityNotFoundException("Subscriber not found"));
    }
}
