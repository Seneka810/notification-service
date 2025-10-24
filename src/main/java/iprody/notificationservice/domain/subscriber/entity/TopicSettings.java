package iprody.notificationservice.domain.subscriber.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class TopicSettings {

    @Enumerated(EnumType.STRING)
    @Column(name = "topic", nullable = false, length = 64)
    private Topic topic;

    @Column(name = "topic_enabled", nullable = false)
    private Boolean enabled;

    public enum Topic {
        SIGNIFICANT,
        MARKETING_CAMPAIGN
    }

    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Class<?> oEffectiveClass = o instanceof HibernateProxy hibernateProxy
                ? hibernateProxy.getHibernateLazyInitializer()
                .getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass =
                this instanceof HibernateProxy hibernateProxy
                        ? hibernateProxy.getHibernateLazyInitializer()
                        .getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) {
            return false;
        }
        TopicSettings that = (TopicSettings) o;
        return getTopic() != null
               && Objects.equals(getTopic(), that.getTopic())
               && getEnabled() != null
               && Objects.equals(getEnabled(), that.getEnabled());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(topic, enabled);
    }
}
