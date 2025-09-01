package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuestion;

import Project.com.example.onlineCourse.application.dto.request.video_question.VidQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = VidQuesMapperHelper.class)
public interface VidQuesMapper {

  @Mapping(source = "videoQuestionSituation.id", target = "vidQuesSituaId")
  VidQuesResponse toVidQuesResponse(VideoQuestion videoQuestion);

  @Mapping(source = "vidQuesSituaId", target = "videoQuestionSituation.id")
  VideoQuestion toVideoQuestion(VidQuesRequest vidQuesRequest);


  List<VidQuesResponse> toVidQuesResponseList(List<VideoQuestion> videos);

  @Mapping(source = "vidQuesSituaId", target = "videoQuestionSituation.id")
  void updateVideoQuestionFromRequest(VidQuesRequest vidQuesRequest, @MappingTarget VideoQuestion videoQuestion);
}
