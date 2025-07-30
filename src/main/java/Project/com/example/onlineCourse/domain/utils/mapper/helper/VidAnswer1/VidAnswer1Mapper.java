package Project.com.example.onlineCourse.domain.utils.mapper.helper.VidAnswer1;

import Project.com.example.onlineCourse.application.dto.request.video_answer_1.VideoAnswer1Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer1Response;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer1;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VidAnswer1MapperHelper.class})
public interface VidAnswer1Mapper {
  VideoAnswer1 toVideoAnswer1(VideoAnswer1Request request);

  @Mapping(source = "videoQuestionSituation1.id", target = "videoQuestionSituation1Id")
  VideoAnswer1Response toVidAnswer1Response(VideoAnswer1 videoAnswer1);

  void updateVideoAnswer1FromRequest(VideoAnswer1Request vidAnswer1Request, @MappingTarget VideoAnswer1 videoAnswer1);

  List<VideoAnswer1Response> toVidAnswer1ResponseList(List<VideoAnswer1> videoAnswer1List);

}
