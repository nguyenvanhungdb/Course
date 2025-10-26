package Project.com.example.onlineCourse.domain.utils.mapper.helper.notify;

import Project.com.example.onlineCourse.domain.entity.NotifyUser;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotifyMapperHelper {

  @Named("mapLongToReceiverIds")
  List<NotifyUser> mapLongToReceiverIds(List<Long> receiverUserIds) {
    if (receiverUserIds == null) {
      return null;
    }
    return receiverUserIds.stream().map(id -> {
      NotifyUser notifyUser = new NotifyUser();
      notifyUser.setId(id);
      return notifyUser;
    }).toList();
  }

  @Named("mapReceiverIdsToLong")
  List<Long> mapReceiverIdsToLong(List<NotifyUser> receiverIds) {
    if (receiverIds == null) {
      return null;
    }
    return receiverIds.stream().map(NotifyUser::getId).toList();
  }
}
