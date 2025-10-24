package iprody.notificationservice.api;

import iprody.notificationservice.domain.subscriber.common.SubscriberMapper;
import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.dto.SubscriberResponseDto;
import iprody.notificationservice.domain.subscriber.service.SubscriberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class SubscriberController implements SubscriberApi {

    private final SubscriberService subscriberService;
    private final SubscriberMapper subscriberMapper;

    public SubscriberController(final SubscriberService subscriberService,
                                final SubscriberMapper subscriberMapper) {
        this.subscriberService = subscriberService;
        this.subscriberMapper = subscriberMapper;
    }

    @Override
    public ResponseEntity<SubscriberResponseDto> addSubscriber(
            final SubscriberRequestDto subscriber) {
        SubscriberResponseDto createdSubscriber = subscriberMapper
                .toDto(subscriberService.addSubscriber(subscriber));
        return new ResponseEntity<>(createdSubscriber, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<SubscriberResponseDto> updateSubscriberSettings(
            final UUID id, final SubscriberRequestDto subscriber) {
        SubscriberResponseDto updatedSubscriberSettings = subscriberMapper
                .toDto(subscriberService.updateSettings(id, subscriber));
        return new ResponseEntity<>(updatedSubscriberSettings, HttpStatus.OK);
    }
}
