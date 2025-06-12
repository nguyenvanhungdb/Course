package Project.com.example.onlineCourse.application.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Data
public class CourseResponse {
  private Long id;
  private String name;
  private String description;
  private int duration;
  private Double averageRating;
  private Long totalLearners;
  private int totalSection;
  private String thumbnailUrl; // Nên trả về URL thay vì Blob

  // Thông tin cơ bản của các mối quan hệ
  private CourseTypeSimpleDto courseType;
  private CourseLevelSimpleDto courseLevel;
  private TopicSimpleDto topic;
//  private UserSimpleDto createdBy; // Đổi tên từ 'user' cho rõ ràng hơn

  // Danh sách các tác giả liên quan
  private List<AuthorSimpleDto> authors;

  // Danh sách các thẻ liên quan
  private List<TagSimpleDto> tags;


  @Data
  @Builder
  public static class CourseTypeSimpleDto {
    private Long id;
    private String name;
  }

  @Data
  @Builder
  public static class CourseLevelSimpleDto {
    private Long id;
    private String name;
  }

  @Data
  @Builder
  public static class TopicSimpleDto {
    private Long id;
    private String name;
  }

  @Data
  @Builder
  public static class AuthorSimpleDto {
    private Long id;
    private String name;
  }

  @Data
  @Builder
  public static class TagSimpleDto {
    private Long id;
    private String name;
  }


}
