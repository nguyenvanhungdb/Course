package Project.com.example.onlineCourse.application.dto.request.course;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CourseRequest {

  @NotNull
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  @NotNull
  @Size(min = 1, max = 1000, message = "Name must be between 1 and 255 characters")
  String description;

  int duration;
  String copyright;
  int isSequential;
  int sortIndex;
  int published;
  int active;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;


  @NotNull
  Long createdBy;
  Long updatedBy;
  String thumbnail;

//  Long certificateId;
//  Long courseTypeId;
//  Long courseLevelId;
//  Long topicId;
//  Long userId;
//  List<Long> sectionId;
//  List<Long> courseAuthorId;
//  Long courseTagId;
//  List<Long> userCourseFollowId;
//  Long commentId;
//  Long courseFollowId;
//  List<Long> courseFagId;
//  List<Long> userRatingCourseId;
//  List<Long> courseNoteId;
//  Long userCourseId;
//  List<Long> packageId;
//  Long courseRatingId;
//  Long courseFeelingId;
}
