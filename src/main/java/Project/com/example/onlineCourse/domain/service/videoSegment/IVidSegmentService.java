package Project.com.example.onlineCourse.domain.service.videoSegment;

import Project.com.example.onlineCourse.application.dto.request.video_segment.VidSegmentRequest;
import Project.com.example.onlineCourse.application.dto.response.VidSegmentResponse;

import java.util.List;

public interface IVidSegmentService {

  VidSegmentResponse getVidSegmentById(Long id);

  VidSegmentResponse createVidSegment(VidSegmentRequest vidSegmentRequest);

  VidSegmentResponse updateVidSegment(Long id, VidSegmentRequest vidSegmentRequest);

  void deleteVidSegment(Long id);

  List<VidSegmentResponse> getAllVidSegmentsByLectureVideoId(Long lectureVideoId);
}
