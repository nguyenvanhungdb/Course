package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "certificates")
public class Certificate {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;
  String image;
  String fileName;
  String fileType;
  String downloadUrl;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;

  @OneToOne
  @JoinColumn(name = "course_id")
  Course course;

  @OneToMany(mappedBy = "certificate", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
  List<UserCertificate> userCertificates;
}
