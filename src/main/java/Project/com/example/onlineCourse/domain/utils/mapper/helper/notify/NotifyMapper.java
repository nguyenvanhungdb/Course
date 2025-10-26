package Project.com.example.onlineCourse.domain.utils.mapper.helper.notify;

import Project.com.example.onlineCourse.application.dto.request.notify.NotifyRequest;
import Project.com.example.onlineCourse.application.dto.response.NotifyResponse;
import Project.com.example.onlineCourse.domain.entity.Notify;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {NotifyMapperHelper.class})
public interface NotifyMapper {

  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(source = "senderId", target = "sender.id", ignore = true)
  @Mapping(source = "receiverUserIds", target = "receiverIds", qualifiedByName = "mapLongToReceiverIds")
  Notify toNotify(NotifyRequest request);

  @Mapping(source = "sender.id", target = "senderId")
  @Mapping(source = "receiverIds", target = "receiverUserIds", qualifiedByName = "mapReceiverIdsToLong")
  NotifyResponse toNotifyResponse(Notify notify);

  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  void updateNotifyFromRequest(NotifyRequest request, @MappingTarget Notify notify);
}
