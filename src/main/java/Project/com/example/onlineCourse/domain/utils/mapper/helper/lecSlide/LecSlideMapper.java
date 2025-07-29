package Project.com.example.onlineCourse.domain.utils.mapper.helper.lecSlide;

import Project.com.example.onlineCourse.application.dto.request.lecture_slide.LecSlideRequest;
import Project.com.example.onlineCourse.application.dto.response.LecSlideResponse;
import Project.com.example.onlineCourse.domain.entity.LectureSlide;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LecSlideMapperHelper.class})
public interface LecSlideMapper {
  LectureSlide toLectureSlide(LecSlideRequest lecSlideRequest);

  @Mapping(source = "section.id", target = "sectionId")
  LecSlideResponse toLecSlideResponse(LectureSlide lectureSlide);

  void updateLectureSlideFromRequest(LecSlideRequest lecSlideRequest, @MappingTarget LectureSlide lectureSlide);

  List<LecSlideResponse> toLecSlideResponseList(List<LectureSlide> lectureSlides);
}
