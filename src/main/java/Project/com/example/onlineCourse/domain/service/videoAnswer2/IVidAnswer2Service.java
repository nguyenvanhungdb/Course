package Project.com.example.onlineCourse.domain.service.videoAnswer2;

import Project.com.example.onlineCourse.application.dto.request.video_answer_2.VideoAnswer2Request;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer2Response;

public interface IVidAnswer2Service {
  VideoAnswer2Response getVideoAnswer2ById(Long id);

  VideoAnswer2Response createVideoAnswer2(VideoAnswer2Request request);

  VideoAnswer2Response updateVideoAnswer2(Long id, VideoAnswer2Request request);

  void deleteVideoAnswer2(Long id);
}
