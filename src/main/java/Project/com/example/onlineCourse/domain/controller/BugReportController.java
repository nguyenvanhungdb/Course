package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.bug_report.BugReportRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.BugReportResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.bug_report.BugReportService;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.bug_report.BugReportMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/bug-reports")
public class BugReportController {
  private final BugReportService bugReportService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createBugReport(@RequestBody @Valid BugReportRequest request) {
    BugReportResponse response = bugReportService.createBugReport(request);
    return responseFactory.successResponseFactory(response, "create bug report success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateBugReport(@PathVariable Long id, @RequestBody @Valid BugReportRequest request) {
    BugReportResponse response = bugReportService.updateBugReport(id, request);
    return responseFactory.successResponseFactory(response, "update bug report success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteBugReport(@PathVariable Long id) {
    bugReportService.deleteBugReport(id);
    return responseFactory.successResponseFactory(null, "delete bug report success", 200);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getBugReportById(@PathVariable Long id) {
    BugReportResponse response = bugReportService.getBugReportById(id);
    return responseFactory.successResponseFactory(response, "get bug report success", 200);
  }
}
