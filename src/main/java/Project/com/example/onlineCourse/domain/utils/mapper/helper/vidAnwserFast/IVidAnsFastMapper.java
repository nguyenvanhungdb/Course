package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnwserFast;

import Project.com.example.onlineCourse.application.dto.request.video_answer_fast.VideoAnswerFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidAnsFastResponse;
import Project.com.example.onlineCourse.domain.entity.VideoAnswerFast;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = VidAnsFastMapperHelper.class)
public interface IVidAnsFastMapper {

  @Mapping(source = "videoQuestionFastId", target = "videoQuestionFast.id")
  VideoAnswerFast toVideoAnswerFast(VideoAnswerFastRequest request);

  @Mapping(source = "videoQuestionFast.id", target = "videoQuestionFastId")
  VidAnsFastResponse toVidAnsFastResponse(VideoAnswerFast videoAnswerFast);

  void updateVideoAnswerFastFromRequest(VideoAnswerFastRequest request, @MappingTarget VideoAnswerFast videoAnswerFast);

  List<VidAnsFastResponse> toListVidAnsFastResponse(List<VideoAnswerFast> videoAnswerFastList);
}
