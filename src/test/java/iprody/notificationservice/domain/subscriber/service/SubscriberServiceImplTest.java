package iprody.notificationservice.domain.subscriber.service;

import iprody.notificationservice.domain.subscriber.common.SubscriberMapper;
import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.dto.SubscriberSettingsRequestDto;
import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import iprody.notificationservice.domain.subscriber.entity.SubscriberSettings;
import iprody.notificationservice.domain.subscriber.repository.SubscriberRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubscriberServiceImplTest {

    @Mock
    private SubscriberRepository subscriberRepository;

    @Mock
    private SubscriberMapper subscriberMapper;

    @InjectMocks
    private SubscriberServiceImpl subscriberService;

    @Test
    void testAddSubscriber_Success() {
        // Arrange
        SubscriberRequestDto requestDto = new SubscriberRequestDto(UUID.randomUUID(),
                "John", "A", "Doe",
                new SubscriberSettingsRequestDto(List.of(), List.of()));
        Subscriber mappedSubscriber = Subscriber.builder()
                .firstName("John")
                .middleName("A")
                .lastName("Doe")
                .settings(new SubscriberSettings())
                .build();
        Subscriber savedSubscriber = Subscriber.builder()
                .id(UUID.randomUUID())
                .firstName("John")
                .middleName("A")
                .lastName("Doe")
                .settings(new SubscriberSettings())
                .build();

        when(subscriberMapper.toEntity(requestDto)).thenReturn(
                mappedSubscriber);
        when(subscriberRepository.save(mappedSubscriber)).thenReturn(
                savedSubscriber);

        // Act
        Subscriber result = subscriberService.addSubscriber(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals(savedSubscriber.getId(), result.getId());
        assertEquals(savedSubscriber.getFirstName(), result.getFirstName());
        verify(subscriberMapper).toEntity(requestDto);
        verify(subscriberRepository).save(mappedSubscriber);
    }

    @Test
    void testAddSubscriber_WithSettings() {
        // Arrange
        SubscriberRequestDto requestDto = new SubscriberRequestDto(UUID.randomUUID(),
                "Jane", "B", "Smith",
                new SubscriberSettingsRequestDto(List.of(), List.of()));
        Subscriber mappedSubscriber = Subscriber.builder()
                .firstName("Jane")
                .middleName("B")
                .lastName("Smith")
                .settings(new SubscriberSettings())
                .build();

        Subscriber savedSubscriber = Subscriber.builder()
                .id(UUID.randomUUID())
                .firstName("Jane")
                .middleName("B")
                .lastName("Smith")
                .settings(new SubscriberSettings())
                .build();
        savedSubscriber.getSettings().setSubscriber(savedSubscriber);

        when(subscriberMapper.toEntity(requestDto)).thenReturn(
                mappedSubscriber);
        when(subscriberRepository.save(mappedSubscriber)).thenReturn(
                savedSubscriber);

        // Act
        Subscriber result = subscriberService.addSubscriber(requestDto);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getSettings());
        assertEquals(result, result.getSettings().getSubscriber());
        verify(subscriberRepository).save(mappedSubscriber);
    }

    @Test
    void testUpdateSettings_Success() {
        // Arrange
        UUID subscriberId = UUID.randomUUID();
        SubscriberRequestDto requestDto = new SubscriberRequestDto(UUID.randomUUID(),
                "Updated", "Middle", "Name",
                new SubscriberSettingsRequestDto(List.of(), List.of()));
        Subscriber existingSubscriber = Subscriber.builder()
                .id(subscriberId)
                .firstName("OldFirst")
                .middleName("OldMiddle")
                .lastName("OldLast")
                .settings(new SubscriberSettings())
                .build();

        Subscriber updatedSubscriber = Subscriber.builder()
                .id(subscriberId)
                .firstName("Updated")
                .middleName("Middle")
                .lastName("Name")
                .settings(new SubscriberSettings())
                .build();

        when(subscriberRepository.findSubscriberById(subscriberId)).thenReturn(
                Optional.of(existingSubscriber));
        doNothing().when(subscriberMapper)
                .updateFromDto(requestDto, existingSubscriber);
        when(subscriberRepository.save(existingSubscriber)).thenReturn(
                updatedSubscriber);

        // Act
        Subscriber result =
                subscriberService.updateSettings(subscriberId, requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Updated", result.getFirstName());
        assertEquals("Middle", result.getMiddleName());
        assertEquals("Name", result.getLastName());
        verify(subscriberRepository).findSubscriberById(subscriberId);
        verify(subscriberMapper).updateFromDto(requestDto, existingSubscriber);
        verify(subscriberRepository).save(existingSubscriber);
    }

    @Test
    void testUpdateSettings_EntityNotFound() {
        // Arrange
        UUID subscriberId = UUID.randomUUID();
        SubscriberRequestDto requestDto = new SubscriberRequestDto(UUID.randomUUID(),
                "Updated", "Middle", "Name",
                new SubscriberSettingsRequestDto(List.of(), List.of()));

        when(subscriberRepository.findSubscriberById(subscriberId)).thenReturn(
                Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () ->
                subscriberService.updateSettings(subscriberId, requestDto));

        verify(subscriberRepository).findSubscriberById(subscriberId);
        verifyNoInteractions(subscriberMapper);
    }
}