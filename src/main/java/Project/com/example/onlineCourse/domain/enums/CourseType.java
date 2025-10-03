package Project.com.example.onlineCourse.domain.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum CourseType {
  SHORT_COURSE(1),
  STANDARD_COURSE(2);

  private final int id;

  CourseType(int id) {
    this.id = id;
  }

  @JsonValue
  public int toValue() {
    return id;
  }
}
