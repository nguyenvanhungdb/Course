package Project.com.example.onlineCourse.domain.service.videoSegment;

import Project.com.example.onlineCourse.application.dto.request.video_segment.VidSegmentRequest;
import Project.com.example.onlineCourse.application.dto.response.VidSegmentResponse;
import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import Project.com.example.onlineCourse.domain.entity.VideoSegment;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.domain.repository.VidSegmentRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.videoSegment.VidSegmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidSegmentService implements IVidSegmentService {
  private final VidSegmentRepository vidSegmentRepository;
  private final VidSegmentMapper vidSegmentMapper;
  private final LecVidRepository lecVidRepository;

  @Override
  public VidSegmentResponse getVidSegmentById(Long id) {
    VideoSegment videoSegment = vidSegmentRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VidSegment not found with id: " + id));
    return vidSegmentMapper.toVidSegmentResponse(videoSegment);
  }

  @Override
  public VidSegmentResponse createVidSegment(VidSegmentRequest vidSegmentRequest) {
    VideoSegment videoSegment = vidSegmentMapper.toVideoSegment(vidSegmentRequest);
    LectureVideo lectureVideo = lecVidRepository.findById(vidSegmentRequest.getLectureVideoId())
            .orElseThrow(() -> new NotFoundException("LectureVideo not found with id: " + vidSegmentRequest.getLectureVideoId()));
    videoSegment.setLectureVideo(lectureVideo);
    return vidSegmentMapper.toVidSegmentResponse(vidSegmentRepository.save(videoSegment));
  }

  @Override
  public VidSegmentResponse updateVidSegment(Long id, VidSegmentRequest vidSegmentRequest) {
    VideoSegment videoSegment = vidSegmentRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VidSegment not found with id: " + id));
    LectureVideo lectureVideo = lecVidRepository.findById(vidSegmentRequest.getLectureVideoId())
            .orElseThrow(() -> new NotFoundException("LectureVideo not found with id: " + vidSegmentRequest.getLectureVideoId()));
    videoSegment.setLectureVideo(lectureVideo);
    vidSegmentMapper.updateVideoSegmentFromRequest(vidSegmentRequest, videoSegment);
    return vidSegmentMapper.toVidSegmentResponse(vidSegmentRepository.save(videoSegment));
  }

  @Override
  public void deleteVidSegment(Long id) {
    VideoSegment videoSegment = vidSegmentRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("VidSegment not found with id: " + id));
    vidSegmentRepository.delete(videoSegment);
  }

  @Override
  public List<VidSegmentResponse> getAllVidSegmentsByLectureVideoId(Long lectureVideoId) {
    List<VideoSegment> videoSegments = vidSegmentRepository.findAllByLectureVideoId(lectureVideoId);
    return vidSegmentMapper.toVidSegmentResponseList(videoSegments);
  }
}
