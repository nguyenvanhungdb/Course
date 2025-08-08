package Project.com.example.onlineCourse.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseResponse {
  Long id;
  String name;
  String description;
  int duration;
  String copyright;
  int isSequential;
  int sortIndex;
  int published;
  int active;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  Long createdBy;
  Long updatedBy;
  Long totalLearners;
  int totalSection;
  String thumbnail;
  Double rating;

  Long certificateId;
  Long courseTypeId;
  Long courseLevelId;
  Long topicId;
  Long userId;
  List<Long> sectionId;
  List<Long> courseAuthorId;
  Long courseTagId;
  List<Long> userCourseFollowId;
  Long commentId;
  Long courseFollowId;
  List<Long> courseFagId;
  List<Long> userRatingCourseId;
  List<Long> courseNoteId;
  Long userCourseId;
  List<Long> packageId;
  Long courseRatingId;
  Long courseFeelingId;
}
