package Project.com.example.onlineCourse.domain.service.videoDiscover;

import Project.com.example.onlineCourse.application.dto.request.video_discover.VidDisRequest;
import Project.com.example.onlineCourse.application.dto.response.VidDisResponse;
import Project.com.example.onlineCourse.domain.entity.VideoDiscover;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecSlideRepository;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.domain.repository.VidDisRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.vidDiscover.VidDiscoverMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VidDiscoverService implements IVidDiscoverService {
  private final VidDisRepository vidDisRepository;
  private final VidDiscoverMapper vidDiscoverMapper;
  private final LecVidRepository lecVidRepository;
  private final LecSlideRepository lecSlideRepository;

  @Override
  public VidDisResponse getVidDisById(Long id) {
    VideoDiscover video = vidDisRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Discover not found"));
    return vidDiscoverMapper.toVideoDiscoverResponse(video);
  }

  @Override
  public VidDisResponse createVidDis(VidDisRequest request) {
    VideoDiscover video = vidDiscoverMapper.toVideoDiscover(request);
    setLectureSlideIfPresent(request, video);
    setLectureVideoIfPresent(request, video);
    return vidDiscoverMapper.toVideoDiscoverResponse(vidDisRepository.save(video));
  }

  private void setLectureVideoIfPresent(VidDisRequest request, VideoDiscover video) {
    if (request.getLectureVideoId() != null) {
      video.setLectureVideo(lecVidRepository.findById(request.getLectureVideoId())
              .orElseThrow(() -> new NotFoundException("Lecture Video not found")));
    }
  }

  private void setLectureSlideIfPresent(VidDisRequest request, VideoDiscover video) {
    if (request.getLectureSlideId() != null) {
      video.setLectureSlide(lecSlideRepository.findById(request.getLectureSlideId())
              .orElseThrow(() -> new NotFoundException("Lecture Slide not found")));
    }
  }

  @Override
  public VidDisResponse updateVidDis(Long id, VidDisRequest request) {
    VideoDiscover video = vidDisRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Discover not found"));
    setLectureSlideIfPresent(request, video);
    setLectureVideoIfPresent(request, video);
    vidDiscoverMapper.updateVideoDiscoverFromRequest(request, video);
    return vidDiscoverMapper.toVideoDiscoverResponse(vidDisRepository.save(video));
  }

  @Override
  public void deleteVidDis(Long id) {
    VideoDiscover video = vidDisRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Video Discover not found"));
    vidDisRepository.delete(video);
  }

  @Override
  public List<VidDisResponse> getAllByLectureVideoId(Long lectureVideoId) {
    List<VideoDiscover> videos = vidDisRepository.findAllByLectureVideoId(lectureVideoId);
    return vidDiscoverMapper.toVideoDiscoverResponseList(videos);
  }

  @Override
  public List<VidDisResponse> getAllByLectureSlideId(Long lectureSlideId) {
    List<VideoDiscover> videos = vidDisRepository.findAllByLectureSlideId(lectureSlideId);
    return vidDiscoverMapper.toVideoDiscoverResponseList(videos);
  }
}
