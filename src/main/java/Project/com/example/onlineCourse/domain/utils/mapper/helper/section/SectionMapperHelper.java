package Project.com.example.onlineCourse.domain.utils.mapper.helper.section;

import Project.com.example.onlineCourse.domain.entity.CourseNote;
import Project.com.example.onlineCourse.domain.entity.LectureQuestion;
import Project.com.example.onlineCourse.domain.entity.LectureSlide;
import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SectionMapperHelper {


  @Named("mapQuestionIdToEntities")
  public List<LectureQuestion> mapQuestionIdToEntities(Long id) {
    if (id == null) return Collections.emptyList();
    LectureQuestion question = new LectureQuestion();
    question.setId(id);
    return Collections.singletonList(question);
  }

  @Named("mapSlideIdToEntities")
  public List<LectureSlide> mapSlideIdToEntities(Long id) {
    if (id == null) return Collections.emptyList();
    LectureSlide slide = new LectureSlide();
    slide.setId(id);
    return Collections.singletonList(slide);
  }

  @Named("mapVideoIdToEntities")
  public List<LectureVideo> mapVideoIdToEntities(Long id) {
    if (id == null) return Collections.emptyList();
    LectureVideo video = new LectureVideo();
    video.setId(id);
    return Collections.singletonList(video);
  }

  @Named("mapNoteIdToEntities")
  public List<CourseNote> mapNoteIdToEntities(Long id) {
    if (id == null) return Collections.emptyList();
    CourseNote note = new CourseNote();
    note.setId(id);
    return Collections.singletonList(note);
  }

  @Named("mapQuestionsToIds")
  public List<Long> mapQuestionsToIds(List<LectureQuestion> list) {
    if (list == null) return Collections.emptyList();
    return list.stream()
            .map(LectureQuestion::getId)
            .collect(Collectors.toList());
  }

  @Named("mapSlidesToIds")
  public List<Long> mapSlidesToIds(List<LectureSlide> list) {
    if (list == null) return Collections.emptyList();
    return list.stream()
            .map(LectureSlide::getId)
            .collect(Collectors.toList());
  }

  @Named("mapVideosToIds")
  public List<Long> mapVideosToIds(List<LectureVideo> list) {
    if (list == null) return Collections.emptyList();
    return list.stream()
            .map(LectureVideo::getId)
            .collect(Collectors.toList());
  }

  @Named("mapNotesToIds")
  public List<Long> mapNotesToIds(List<CourseNote> list) {
    if (list == null) return Collections.emptyList();
    return list.stream()
            .map(CourseNote::getId)
            .collect(Collectors.toList());
  }
}
