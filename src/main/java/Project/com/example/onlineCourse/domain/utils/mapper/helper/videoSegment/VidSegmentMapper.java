package Project.com.example.onlineCourse.domain.utils.mapper.helper.videoSegment;

import Project.com.example.onlineCourse.application.dto.request.video_segment.VidSegmentRequest;
import Project.com.example.onlineCourse.application.dto.response.VidSegmentResponse;
import Project.com.example.onlineCourse.domain.entity.VideoSegment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VidSegmentMapperHelper.class})
public interface VidSegmentMapper {
  VideoSegment toVideoSegment(VidSegmentRequest vidSegmentRequest);

  @Mapping(source = "lectureVideo.id", target = "lectureVideoId")
  VidSegmentResponse toVidSegmentResponse(VideoSegment vidSegment);

  List<VidSegmentResponse> toVidSegmentResponseList(List<VideoSegment> videoSegments);

  void updateVideoSegmentFromRequest(VidSegmentRequest vidSegmentRequest, @MappingTarget VideoSegment videoSegment);
}
