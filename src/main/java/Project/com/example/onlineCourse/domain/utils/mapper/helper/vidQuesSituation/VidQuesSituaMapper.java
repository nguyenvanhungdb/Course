package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuesSituation;

import Project.com.example.onlineCourse.application.dto.request.video_question_situation.VidQuesSituaRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesSituaResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionSituation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VidQuesSituaMapperHelper.class})
public interface VidQuesSituaMapper {
  VideoQuestionSituation toVideoQuestionSituation(VidQuesSituaRequest vidQuesSituaRequest);

  @Mapping(source = "lectureVideo.id", target = "lectureVideoId")
  @Mapping(source = "lectureSlide.id", target = "lectureSlideId")
  VidQuesSituaResponse toVidQuesSituaResponse(VideoQuestionSituation videoQuestionSituation);

  void updateVideoQuestionSituationFromRequest(VidQuesSituaRequest vidQuesSituaRequest, @MappingTarget VideoQuestionSituation videoQuestionSituation);

  List<VidQuesSituaResponse> toVidQuesSituaResponseList(List<VideoQuestionSituation> videoQuestionSituationList);
}
