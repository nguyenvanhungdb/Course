package Project.com.example.onlineCourse.domain.utils.mapper.helper.vidVoice;

import Project.com.example.onlineCourse.application.dto.request.video_voice.VidVoiceRequest;
import Project.com.example.onlineCourse.application.dto.response.VidVoiceResponse;
import Project.com.example.onlineCourse.domain.entity.VideoVoice;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = VidVoiceMapperHelper.class)
public interface VidVoiceMapper {

  @Mapping(source = "lectureSlideId", target = "lectureSlide.id")
  @Mapping(source = "lectureVideoId", target = "lectureVideo.id")
  VideoVoice toVideoVoice(VidVoiceRequest request);

  @Mapping(source = "lectureSlide.id", target = "lectureSlideId")
  @Mapping(source = "lectureVideo.id", target = "lectureVideoId")
  VidVoiceResponse toVidVoiceResponse(VideoVoice videoVoice);

  @Mapping(source = "lectureSlideId", target = "lectureSlide", qualifiedByName = "mapLectureSlide")
  @Mapping(source = "lectureVideoId", target = "lectureVideo", qualifiedByName = "mapLectureVideo")
  void updateVideoVoiceFromRequest(VidVoiceRequest request, @MappingTarget VideoVoice videoVoice);

  List<VidVoiceResponse> toListVidVoiceResponse(List<VideoVoice> videoVoiceList);
}
