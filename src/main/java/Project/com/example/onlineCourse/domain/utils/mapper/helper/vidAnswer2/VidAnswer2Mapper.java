package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer2;

import Project.com.example.onlineCourse.application.dto.request.video_answer_2.VideoAnswer2Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer2Response;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer2;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = VidAnswer2MapperHelper.class)
public interface VidAnswer2Mapper {

  @Mapping(source = "videoQuestionId", target = "videoQuestion", qualifiedByName = "toVideoQuestion")
  VideoAnswer2 toVideoAnswer2(VideoAnswer2Request request);

  @Mapping(source = "videoQuestion.id", target = "videoQuestionId")
  VideoAnswer2Response toVideoAnswer2Response(VideoAnswer2 videoAnswer2);

  @Mapping(source = "videoQuestionId", target = "videoQuestion", qualifiedByName = "toVideoQuestion")
  void updateVideoAnswer2FromRequest(VideoAnswer2Request request, @MappingTarget VideoAnswer2 videoAnswer2);

  List<VideoAnswer2Response> toVideoAnswer2ResponseList(List<VideoAnswer2> videoAnswer2List);
}
