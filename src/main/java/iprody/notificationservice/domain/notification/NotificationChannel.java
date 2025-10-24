package iprody.notificationservice.domain.notification;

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
public class NotificationChannel {

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", nullable = false, length = 32)
    private ChannelName channel;

    @Column(name = "channel_address", nullable = false, length = 255)
    private String address;

    @Column(name = "channel_enabled", nullable = false)
    private Boolean enabled;

    public enum ChannelName {
        EMAIL,
        TELEGRAM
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
        NotificationChannel that = (NotificationChannel) o;
        return getChannel() != null
               && Objects.equals(getChannel(), that.getChannel())
               && getAddress() != null
               && Objects.equals(getAddress(), that.getAddress())
               && getEnabled() != null
               && Objects.equals(getEnabled(), that.getEnabled());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(channel, address, enabled);
    }
}
