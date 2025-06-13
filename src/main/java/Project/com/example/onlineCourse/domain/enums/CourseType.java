package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CourseType {
  SHORT_COURSE(1),
  STANDARD_COURSE(2);

  final int id;
  
  @JsonValue
  public int toValue() {
    return id;
  }
}
