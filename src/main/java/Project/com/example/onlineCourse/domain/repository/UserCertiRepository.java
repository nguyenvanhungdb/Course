package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Certificate;
import Project.com.example.onlineCourse.domain.entity.UserCertificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserCertiRepository extends JpaRepository<UserCertificate, Long> {
  void deleteAllByCertificateId(Long id);

  void deleteByCertificate(Certificate cer);
}
