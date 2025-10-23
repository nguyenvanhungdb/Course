package Project.com.example.onlineCourse.domain.service.report;

import Project.com.example.onlineCourse.application.dto.request.report.ReportRequest;
import Project.com.example.onlineCourse.application.dto.response.ReportResponse;
import Project.com.example.onlineCourse.domain.entity.Report;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.ReportRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.report.ReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportService implements IReportService {
  private final ReportMapper reportMapper;
  private final ReportRepository reportRepository;

  @Override
  public ReportResponse createReport(ReportRequest request) {
    Report report = reportMapper.toReport(request);
    return reportMapper.toReportResponse(reportRepository.save(report));
  }

  @Override
  public ReportResponse getReportById(Long id) {
    Report report = reportRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Report not found"));
    return reportMapper.toReportResponse(report);
  }
}
