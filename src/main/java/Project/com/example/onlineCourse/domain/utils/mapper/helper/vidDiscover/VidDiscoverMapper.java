package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidDiscover;

import Project.com.example.onlineCourse.application.dto.request.video_discover.VidDisRequest;
import Project.com.example.onlineCourse.application.dto.response.VidDisResponse;
import Project.com.example.onlineCourse.domain.entity.VideoDiscover;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VidDiscoverMapperHelper.class})
public interface VidDiscoverMapper {
  VideoDiscover toVideoDiscover(VidDisRequest vidDisRequest);

  @Mapping(source = "lectureVideo.id", target = "lectureVideoId")
  @Mapping(source = "lectureSlide.id", target = "lectureSlideId")
  VidDisResponse toVideoDiscoverResponse(VideoDiscover videoDiscover);

  void updateVideoDiscoverFromRequest(VidDisRequest vidDisRequest, @MappingTarget VideoDiscover videoDiscover);

  List<VidDisResponse> toVideoDiscoverResponseList(List<VideoDiscover> videoDiscoverList);
}
