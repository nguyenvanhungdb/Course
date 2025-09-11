package Project.com.example.onlineCourse.domain.controller;


import Project.com.example.onlineCourse.application.dto.request.section.SectionRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.SectionResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.section.SectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/sections")
public class SectionController {
  private final SectionService sectionService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createSection(@Valid @RequestBody SectionRequest request) {
    SectionResponse section = sectionService.create(request);
    return responseFactory.successResponseFactory(section, "Section created successfully", HttpStatus.OK.value());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteSection(@PathVariable Long id) {
    sectionService.deleteById(id);
    return responseFactory.successResponseFactory(null, "Section deleted successfully", HttpStatus.OK.value());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateSection(@PathVariable Long id, @Valid @RequestBody SectionRequest request) {
    SectionResponse section = sectionService.updateById(id, request);
    return responseFactory.successResponseFactory(section, "Section updated successfully", HttpStatus.OK.value());
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getSectionById(@PathVariable Long id) {
    SectionResponse section = sectionService.getBySectionId(id);
    return responseFactory.successResponseFactory(section, "Section retrieved successfully", HttpStatus.OK.value());
  }

  @GetMapping("/course/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllSectionByCourseId(@PathVariable Long id) {
    List<SectionResponse> sections = sectionService.getAllSectionsByCourseId(id);
    return responseFactory.successResponseFactory(sections, "Sections retrieved successfully", HttpStatus.OK.value());
  }

}
