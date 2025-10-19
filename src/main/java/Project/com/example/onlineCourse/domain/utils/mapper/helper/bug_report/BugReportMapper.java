package Project.com.example.onlineCourse.domain.utils.mapper.helper.bug_report;

import Project.com.example.onlineCourse.application.dto.request.bug_report.BugReportRequest;
import Project.com.example.onlineCourse.application.dto.response.BugReportResponse;
import Project.com.example.onlineCourse.domain.entity.BugReport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = BugReportMapperHelper.class)
public interface BugReportMapper {

  @Mapping(source = "userId", target = "user.id")
  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  BugReport toBugReport(BugReportRequest request);

  @Mapping(source = "user.id", target = "userId")
  BugReportResponse toBugReportResponse(BugReport bugReport);

  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  void updateBugReportFromRequest(BugReportRequest request, @MappingTarget BugReport bugReport);
}
