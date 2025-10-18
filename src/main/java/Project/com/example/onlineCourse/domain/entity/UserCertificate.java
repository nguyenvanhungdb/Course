package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "user_certificates", uniqueConstraints = @UniqueConstraint(columnNames = {"certificate_id", "user_id"}))
public class UserCertificate {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  @ManyToOne()
  @JoinColumn(name = "certificate_id")
  Certificate certificate;

  @ManyToOne()
  @JoinColumn(name = "user_id")
  User user;

  LocalDateTime issuedAt;
}
