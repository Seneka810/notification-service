package iprody.notificationservice.domain.subscriber.repository;

import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SubscriberRepository extends JpaRepository<Subscriber, UUID> {

    @EntityGraph(attributePaths = {
            "settings",
            "settings.channels",
            "settings.topics"})
    Optional<Subscriber> findSubscriberById(UUID id);

    Optional<Subscriber> findSubscriberByUserId(UUID id);
}
