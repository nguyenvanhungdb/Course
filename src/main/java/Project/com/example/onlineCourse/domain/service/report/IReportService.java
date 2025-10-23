package Project.com.example.onlineCourse.domain.service.report;

import Project.com.example.onlineCourse.application.dto.request.report.ReportRequest;
import Project.com.example.onlineCourse.application.dto.response.ReportResponse;

public interface IReportService {
  ReportResponse createReport(ReportRequest request);

  ReportResponse getReportById(Long id);
}
