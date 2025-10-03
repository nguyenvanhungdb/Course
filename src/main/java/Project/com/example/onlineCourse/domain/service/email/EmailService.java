package Project.com.example.onlineCourse.domain.service.email;

import Project.com.example.onlineCourse.application.dto.request.email.EmailDto;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
  private final JavaMailSender javaMailSender;

  public EmailDto sendMail(EmailDto email) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom("<hungnguyenhouk23@gmail.com>");
    message.setTo(email.getTo());
    message.setSubject(email.getSubject());
    message.setText(email.getBody());

    javaMailSender.send(message);
    return email;
  }
}
