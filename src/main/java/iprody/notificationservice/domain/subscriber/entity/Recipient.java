package iprody.notificationservice.domain.subscriber.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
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
public class Recipient {

    @Column(name = "recipient_first_name", nullable = false, length = 128)
    private String firstName;

    @Column(name = "recipient_middle_name", nullable = false, length = 128)
    private String middleName;

    @Column(name = "recipient_last_name", nullable = false, length = 128)
    private String lastName;

    @Column(name = "recipient_address", nullable = false, length = 255)
    private String address;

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
        Recipient recipient = (Recipient) o;
        return getFirstName() != null
               && Objects.equals(getFirstName(), recipient.getFirstName())
               && getMiddleName() != null
               && Objects.equals(getMiddleName(), recipient.getMiddleName())
               && getLastName() != null
               && Objects.equals(getLastName(), recipient.getLastName())
               && getAddress() != null
               && Objects.equals(getAddress(), recipient.getAddress());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(firstName,
                middleName,
                lastName,
                address);
    }
}
