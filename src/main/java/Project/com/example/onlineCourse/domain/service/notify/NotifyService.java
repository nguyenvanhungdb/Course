package Project.com.example.onlineCourse.domain.service.notify;

import Project.com.example.onlineCourse.application.dto.request.notify.NotifyRequest;
import Project.com.example.onlineCourse.application.dto.response.NotifyResponse;
import Project.com.example.onlineCourse.domain.entity.Notify;
import Project.com.example.onlineCourse.domain.entity.NotifyUser;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.AuthorRepository;
import Project.com.example.onlineCourse.domain.repository.NotifyRepository;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.notify.NotifyMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotifyService implements INotifyService {
  private final NotifyRepository notifyRepository;
  private final NotifyMapper notifyMapper;
  private final AuthorRepository authorRepository;
  private final UserRepository userRepository;

  @Override
  public NotifyResponse createNotify(NotifyRequest request) {
    Notify notify = notifyMapper.toNotify(request);
    User sender = userRepository.findById(request.getSenderId())
            .orElseThrow(() -> new NotFoundException("User not found with id:" + request.getSenderId()));
    notify.setSender(sender);
    boolean isAdmin = sender.getRole().stream().anyMatch(role -> role.getRole().getName().equals("ROLE_ADMIN"));
    boolean isAuthor = authorRepository.existsByUser_Id(request.getSenderId());
    if (!isAdmin && !isAuthor) {
      throw new RuntimeException("Only admin or author can send notification");
    }
    List<NotifyUser> notifyUsers = request.getReceiverUserIds().stream().map(userId -> {
      User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
      NotifyUser noti = new NotifyUser();
      noti.setUser(user);
      noti.setNotify(notify);
      return noti;
    }).toList();
    notify.setReceiverIds(notifyUsers);
    return notifyMapper.toNotifyResponse(notifyRepository.save(notify));
  }

  @Override
  public NotifyResponse updateNotify(NotifyRequest request, Long id) {
    Notify notify = notifyRepository.findById(id).orElseThrow(() -> new NotFoundException("Notify not found"));
    notifyMapper.updateNotifyFromRequest(request, notify);
    return notifyMapper.toNotifyResponse(notifyRepository.save(notify));
  }

  @Override
  public void deleteNotify(Long id) {
    Notify notify = notifyRepository.findById(id).orElseThrow(() -> new NotFoundException("Notify not found"));
    notifyRepository.delete(notify);
  }

  @Override
  public NotifyResponse getNotifyById(Long id) {
    Notify notify = notifyRepository.findById(id).orElseThrow(() -> new NotFoundException("Notify not found"));
    return notifyMapper.toNotifyResponse(notify);
  }
}
