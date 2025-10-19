package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.BugReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BugReportRepository extends JpaRepository<BugReport, Long> {
}
