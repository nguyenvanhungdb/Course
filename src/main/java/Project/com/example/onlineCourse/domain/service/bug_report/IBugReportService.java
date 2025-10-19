package Project.com.example.onlineCourse.domain.service.bug_report;

import Project.com.example.onlineCourse.application.dto.request.bug_report.BugReportRequest;
import Project.com.example.onlineCourse.application.dto.response.BugReportResponse;

public interface IBugReportService {
  BugReportResponse createBugReport(BugReportRequest request);

  BugReportResponse updateBugReport(Long id, BugReportRequest request);

  void deleteBugReport(Long id);

  BugReportResponse getBugReportById(Long id);
}
