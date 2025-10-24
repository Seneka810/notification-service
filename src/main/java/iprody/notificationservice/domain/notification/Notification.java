package iprody.notificationservice.domain.notification;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

import java.time.Instant;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Notification {

    @Column(name = "notification_scheduled_for", nullable = false)
    private Instant scheduledFor;

    @Column(name = "content", nullable = false, length = 2048)
    private String content;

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
        Notification that = (Notification) o;
        return getScheduledFor() != null
               && Objects.equals(getScheduledFor(), that.getScheduledFor())
               && getContent() != null
               && Objects.equals(getContent(), that.getContent());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(scheduledFor, content);
    }
}
