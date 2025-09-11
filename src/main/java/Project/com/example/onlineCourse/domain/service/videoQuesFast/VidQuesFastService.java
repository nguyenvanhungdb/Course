package Project.com.example.onlineCourse.domain.service.videoQuesFast;

import Project.com.example.onlineCourse.application.dto.request.video_question_fast.VidQuesFastRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesFastResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionFast;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecSlideRepository;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.domain.repository.VidQuesFastRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuesFast.VidQuesFastMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidQuesFastService implements IVidQuesFastService {
  private final VidQuesFastRepository vidQuesFastRepository;
  private final VidQuesFastMapper vidQuesFastMapper;
  private final LecVidRepository lecVidRepository;
  private final LecSlideRepository lecSlideRepository;

  @Override
  public VidQuesFastResponse getVidQuesFastById(Long id) {
    VideoQuestionFast video = vidQuesFastRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Fast not found"));
    return vidQuesFastMapper.toVidQuesFastResponse(video);
  }

  @Override
  public VidQuesFastResponse createVidQuesFast(VidQuesFastRequest request) {
    VideoQuestionFast video = vidQuesFastMapper.toVideoQuestionFast(request);
    setLectureSlideIfPresent(request, video);
    setLectureVideoIfPresent(request, video);
    return vidQuesFastMapper.toVidQuesFastResponse(vidQuesFastRepository.save(video));
  }

  private void setLectureVideoIfPresent(VidQuesFastRequest request, VideoQuestionFast video) {
    if (request.getLectureVideoId() != null) {
      video.setLectureVideo(lecVidRepository.findById(request.getLectureVideoId())
              .orElseThrow(() -> new NotFoundException("Lecture Video not found")));
    }
  }

  private void setLectureSlideIfPresent(VidQuesFastRequest request, VideoQuestionFast video) {
    if (request.getLectureSlideId() != null) {
      video.setLectureSlide(lecSlideRepository.findById(request.getLectureSlideId())
              .orElseThrow(() -> new NotFoundException("Lecture Slide not found")));
    }
  }

  @Override
  public VidQuesFastResponse updateVidQuesFast(Long id, VidQuesFastRequest request) {
    VideoQuestionFast video = vidQuesFastRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Fast not found"));
    setLectureSlideIfPresent(request, video);
    setLectureVideoIfPresent(request, video);
    vidQuesFastMapper.updateVideoQuestionFastFromRequest(request, video);
    return vidQuesFastMapper.toVidQuesFastResponse(vidQuesFastRepository.save(video));
  }

  @Override
  public void deleteVidQuesFast(Long id) {
    VideoQuestionFast video = vidQuesFastRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Fast not found"));
    vidQuesFastRepository.delete(video);
  }

  @Override
  public List<VidQuesFastResponse> getAllByLectureVideoId(Long lectureVideoId) {
    List<VideoQuestionFast> videos = vidQuesFastRepository.findAllByLectureVideoId(lectureVideoId);
    return vidQuesFastMapper.toVidQuesFastResponseList(videos);
  }

  @Override
  public List<VidQuesFastResponse> getAllByLectureSlideId(Long lectureSlideId) {
    List<VideoQuestionFast> videos = vidQuesFastRepository.findAllByLectureSlideId(lectureSlideId);
    return vidQuesFastMapper.toVidQuesFastResponseList(videos);
  }
}
