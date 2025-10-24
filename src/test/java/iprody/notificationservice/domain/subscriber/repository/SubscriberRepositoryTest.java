package iprody.notificationservice.domain.subscriber.repository;

import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import iprody.notificationservice.domain.subscriber.entity.SubscriberSettings;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class SubscriberRepositoryTest {

    @Autowired
    private SubscriberRepository subscriberRepository;

    @Test
    void testFindSubscriberById_WhenSubscriberExists() {
        // Arrange
        SubscriberSettings settings = SubscriberSettings.builder()
                .channels(null)
                .topics(null)
                .build();
        Subscriber subscriber = Subscriber.builder()
                .firstName("John")
                .middleName("A.")
                .lastName("Doe")
                .settings(settings)
                .createdAt(Instant.now())
                .build();
        settings.setSubscriber(subscriber);

        subscriber = subscriberRepository.save(subscriber);
        UUID subscriberId = subscriber.getId();

        // Act
        Optional<Subscriber> result =
                subscriberRepository.findSubscriberById(subscriberId);

        // Assert
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(subscriberId);
        assertThat(result.get().getFirstName()).isEqualTo("John");
        assertThat(result.get().getMiddleName()).isEqualTo("A.");
        assertThat(result.get().getLastName()).isEqualTo("Doe");
        assertThat(result.get().getSettings()).isNotNull();
    }

    @Test
    void testFindSubscriberById_WhenSubscriberDoesNotExist() {
        // Arrange
        UUID nonexistentId = UUID.randomUUID();

        // Act
        Optional<Subscriber> result =
                subscriberRepository.findSubscriberById(nonexistentId);

        // Assert
        assertThat(result).isNotPresent();
    }
}