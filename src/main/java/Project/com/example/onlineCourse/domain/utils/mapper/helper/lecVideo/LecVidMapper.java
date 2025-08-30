package Project.com.example.onlineCourse.domain.utils.mapper.helper.lecVideo;

import Project.com.example.onlineCourse.application.dto.request.lecture_video.LecVidRequest;
import Project.com.example.onlineCourse.application.dto.response.LecVidResponse;
import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LecVidMapperHelper.class})
public interface LecVidMapper {

  @Mapping(source = "sectionId", target = "section.id")
  @Mapping(source = "lectureQuestionId", target = "lectureQuestion.id")
  @Mapping(source = "lectureSlideId", target = "lectureSlide.id")
  LectureVideo toLectureVideo(LecVidRequest lecVidRequest);

  @Mapping(source = "section.id", target = "sectionId")
  @Mapping(source = "lectureQuestion.id", target = "lectureQuestionId")
  @Mapping(source = "lectureSlide.id", target = "lectureSlideId")
  LecVidResponse toLecVidResponse(LectureVideo lectureVideo);

  void updateLectureVideoFromRequest(LecVidRequest lecVidRequest, @MappingTarget LectureVideo lectureVideo);

  List<LecVidResponse> toLecVidResponseList(List<LectureVideo> lectureVideos);
}
