package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.report.ReportRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.ReportResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.report.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/reports")
public class ReportController {
  private final ReportService reportService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createReport(@RequestBody @Valid ReportRequest request) {
    ReportResponse response = reportService.createReport(request);
    return responseFactory.successResponseFactory(response, "create report success", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getReportById(@PathVariable Long id) {
    ReportResponse response = reportService.getReportById(id);
    return responseFactory.successResponseFactory(response, "get report success", 200);
  }
}
