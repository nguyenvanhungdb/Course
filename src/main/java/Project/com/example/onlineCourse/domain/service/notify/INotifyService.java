package Project.com.example.onlineCourse.domain.service.notify;

import Project.com.example.onlineCourse.application.dto.request.notify.NotifyRequest;
import Project.com.example.onlineCourse.application.dto.response.NotifyResponse;

public interface INotifyService {
  NotifyResponse createNotify(NotifyRequest request);

  NotifyResponse updateNotify(NotifyRequest request, Long id);

  void deleteNotify(Long id);

  NotifyResponse getNotifyById(Long id);
}
