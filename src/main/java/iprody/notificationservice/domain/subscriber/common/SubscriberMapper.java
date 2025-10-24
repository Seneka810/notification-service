package iprody.notificationservice.domain.subscriber.common;

import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.dto.SubscriberResponseDto;
import iprody.notificationservice.domain.subscriber.entity.Subscriber;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface SubscriberMapper {
    Subscriber toEntity(SubscriberRequestDto subscriberRequestDto);

    SubscriberResponseDto toDto(Subscriber subscriber);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(SubscriberRequestDto source,
                       @MappingTarget Subscriber target);

}
