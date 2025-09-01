package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer;

import Project.com.example.onlineCourse.application.dto.request.video_answer.VideoAnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswerResponse;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer1.VidAnswerMapperHelper.class)
public interface IVidAnswerMapper {
  VideoAnswer toVideoAnswer(VideoAnswerRequest request);

  @Mapping(source = "videoQuestionSituation.id", target = "videoQuestionSituationId")
  VideoAnswerResponse toVidAnswerResponse(VideoAnswer videoAnswer);

  void updateVideoAnswerFromRequest(VideoAnswerRequest vidAnswerRequest, @MappingTarget VideoAnswer videoAnswer);

  List<VideoAnswerResponse> toVidAnswerResponseList(List<VideoAnswer> videoAnswerList);
}
