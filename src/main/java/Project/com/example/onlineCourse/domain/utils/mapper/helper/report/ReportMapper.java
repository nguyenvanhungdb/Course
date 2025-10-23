package Project.com.example.onlineCourse.domain.utils.mapper.helper.report;

import Project.com.example.onlineCourse.application.dto.request.report.ReportRequest;
import Project.com.example.onlineCourse.application.dto.response.ReportResponse;
import Project.com.example.onlineCourse.domain.entity.Report;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = ReportMapperHelper.class)
public interface ReportMapper {

  @Mapping(source = "userReportedId", target = "userReportedId.id")
  @Mapping(source = "targetId", target = "targetId.id")
  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  Report toReport(ReportRequest request);

  @Mapping(source = "userReportedId.id", target = "userReportedId")
  @Mapping(source = "targetId.id", target = "targetId")
  ReportResponse toReportResponse(Report report);
}
