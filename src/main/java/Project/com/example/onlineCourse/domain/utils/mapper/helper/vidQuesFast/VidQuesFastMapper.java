package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuesFast;

import Project.com.example.onlineCourse.application.dto.request.video_question_fast.VidQuesFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesFastResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionFast;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VidQuesFastMapperHelper.class})
public interface VidQuesFastMapper {
  VideoQuestionFast toVideoQuestionFast(VidQuesFastRequest vidQuesFastRequest);

  @Mapping(source = "lectureVideo.id", target = "lectureVideoId")
  @Mapping(source = "lectureSlide.id", target = "lectureSlideId")
  VidQuesFastResponse toVidQuesFastResponse(VideoQuestionFast videoQuestionFast);

  void updateVideoQuestionFastFromRequest(VidQuesFastRequest vidQuesFastRequest, @MappingTarget VideoQuestionFast videoQuestionFast);

  List<VidQuesFastResponse> toVidQuesFastResponseList(List<VideoQuestionFast> videoQuestionFastList);
}
