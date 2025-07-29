package Project.com.example.onlineCourse.domain.service.videoQuesSitua;

import Project.com.example.onlineCourse.application.dto.request.video_question_situation.VidQuesSituaRequest;
import Project.com.example.onlineCourse.application.dto.response.VidQuesSituaResponse;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionSituation1;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecSlideRepository;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.domain.repository.VidQuesSituaRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidQuesSituation.VidQuesSituaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidQuesSituaService implements IVidQuesSituaService {
  private final VidQuesSituaRepository vidQuesSituaRepository;
  private final VidQuesSituaMapper vidQuesSituaMapper;
  private final LecVidRepository lecVidRepository;
  private final LecSlideRepository lecSlideRepository;


  @Override
  public VidQuesSituaResponse getVidQuesSituaById(Long id) {
    VideoQuestionSituation1 video = vidQuesSituaRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Situation not found"));
    return vidQuesSituaMapper.toVidQuesSituaResponse(video);
  }

  @Override
  public VidQuesSituaResponse createVidQuesSitua(VidQuesSituaRequest request) {
    VideoQuestionSituation1 situation = vidQuesSituaMapper.toVideoQuestionSituation1(request);
    setLectureVideoIfPresent(request, situation);
    setLectureSlideIfPresent(request, situation);
    VideoQuestionSituation1 saved = vidQuesSituaRepository.save(situation);
    return vidQuesSituaMapper.toVidQuesSituaResponse(saved);
  }

  private void setLectureVideoIfPresent(VidQuesSituaRequest request, VideoQuestionSituation1 situation) {
    Long lectureVideoId = request.getLectureVideoId();
    if (lectureVideoId != null) {
      situation.setLectureVideo(
              lecVidRepository.findById(lectureVideoId)
                      .orElseThrow(() -> new NotFoundException("Lecture Video not found"))
      );
    }
  }

  private void setLectureSlideIfPresent(VidQuesSituaRequest request, VideoQuestionSituation1 situation) {
    Long lectureSlideId = request.getLectureSlideId();
    if (lectureSlideId != null) {
      situation.setLectureSlide(
              lecSlideRepository.findById(lectureSlideId)
                      .orElseThrow(() -> new NotFoundException("Lecture Slide not found"))
      );
    }
  }


  @Override
  public VidQuesSituaResponse updateVidQuesSitua(Long id, VidQuesSituaRequest request) {
    VideoQuestionSituation1 situation = vidQuesSituaRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Situation not found"));
    setLectureVideoIfPresent(request, situation);
    setLectureSlideIfPresent(request, situation);
    vidQuesSituaMapper.updateVideoQuestionSituation1FromRequest(request, situation);
    return vidQuesSituaMapper.toVidQuesSituaResponse(vidQuesSituaRepository.save(situation));
  }

  @Override
  public void deleteVidQuesSitua(Long id) {
    VideoQuestionSituation1 video = vidQuesSituaRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Question Situation not found"));
    vidQuesSituaRepository.delete(video);
  }

  @Override
  public List<VidQuesSituaResponse> getAllByLectureVideoId(Long lectureVideoId) {
    List<VideoQuestionSituation1> situations = vidQuesSituaRepository.findAllByLectureVideoId(lectureVideoId);
    return vidQuesSituaMapper.toVidQuesSituaResponseList(situations);
  }

  @Override
  public List<VidQuesSituaResponse> getAllByLectureSlideId(Long lectureSlideId) {
    List<VideoQuestionSituation1> videos = vidQuesSituaRepository.findAllByLectureSlideId(lectureSlideId);
    return vidQuesSituaMapper.toVidQuesSituaResponseList(videos);
  }

}
