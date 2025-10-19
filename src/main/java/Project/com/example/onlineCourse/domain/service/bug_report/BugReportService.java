package Project.com.example.onlineCourse.domain.service.bug_report;

import Project.com.example.onlineCourse.application.dto.request.bug_report.BugReportRequest;
import Project.com.example.onlineCourse.application.dto.response.BugReportResponse;
import Project.com.example.onlineCourse.domain.entity.BugReport;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.BugReportRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.bug_report.BugReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BugReportService implements IBugReportService {
  private final BugReportRepository bugReportRepository;
  private final BugReportMapper bugReportMapper;

  @Override
  public BugReportResponse createBugReport(BugReportRequest request) {
    BugReport bug = bugReportMapper.toBugReport(request);
    return bugReportMapper.toBugReportResponse(bugReportRepository.save(bug));
  }

  @Override
  public BugReportResponse updateBugReport(Long id, BugReportRequest request) {
    BugReport bug = bugReportRepository.findById(id).orElseThrow(() -> new NotFoundException("Bug report not found"));
    bugReportMapper.updateBugReportFromRequest(request, bug);
    return bugReportMapper.toBugReportResponse(bugReportRepository.save(bug));
  }

  @Override
  public void deleteBugReport(Long id) {
    BugReport bug = bugReportRepository.findById(id).orElseThrow(() -> new NotFoundException("Bug report not found"));
    bugReportRepository.delete(bug);
  }

  @Override
  public BugReportResponse getBugReportById(Long id) {
    BugReport bug = bugReportRepository.findById(id).orElseThrow(() -> new NotFoundException("Bug report not found"));
    return bugReportMapper.toBugReportResponse(bug);
  }
}
