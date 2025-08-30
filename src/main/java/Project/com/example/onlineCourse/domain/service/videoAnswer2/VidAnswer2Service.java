package Project.com.example.onlineCourse.domain.service.videoAnswer2;

import Project.com.example.onlineCourse.application.dto.request.video_answer_2.VideoAnswer2Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer2Response;
import Project.com.example.onlineCourse.domain.entity.VideoAnswer2;
import Project.com.example.onlineCourse.domain.repository.VideoAnswer2Repository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidAnswer2.VidAnswer2Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VidAnswer2Service implements IVidAnswer2Service {
  private final VideoAnswer2Repository videoAnswer2Repository;
  private final VidAnswer2Mapper vidAnswer2Mapper;

  @Override
  public VideoAnswer2Response getVideoAnswer2ById(Long id) {
    VideoAnswer2 video = videoAnswer2Repository.findById(id)
            .orElseThrow(() -> new RuntimeException("VideoAnswer2 not found"));
    return vidAnswer2Mapper.toVideoAnswer2Response(video);
  }

  @Override
  public VideoAnswer2Response createVideoAnswer2(VideoAnswer2Request request) {
    VideoAnswer2 video = vidAnswer2Mapper.toVideoAnswer2(request);
    return vidAnswer2Mapper.toVideoAnswer2Response(videoAnswer2Repository.save(video));
  }

  @Override
  public VideoAnswer2Response updateVideoAnswer2(Long id, VideoAnswer2Request request) {
    VideoAnswer2 video = videoAnswer2Repository.findById(id)
            .orElseThrow(() -> new RuntimeException("VideoAnswer2 not found"));
    vidAnswer2Mapper.updateVideoAnswer2FromRequest(request, video);
    return vidAnswer2Mapper.toVideoAnswer2Response(videoAnswer2Repository.save(video));
  }

  @Override
  public void deleteVideoAnswer2(Long id) {
    VideoAnswer2 video = videoAnswer2Repository.findById(id)
            .orElseThrow(() -> new RuntimeException("VideoAnswer2 not found"));
    videoAnswer2Repository.delete(video);
  }
}
