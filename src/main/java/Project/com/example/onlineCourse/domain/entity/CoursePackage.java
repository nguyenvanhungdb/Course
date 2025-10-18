package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ResultStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "course_packages")
public class CoursePackage {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;
  String description;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
  ResultStatus isVip;

  @OneToMany(mappedBy = "coursePackage", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<UserPackage> userPackages;

  @OneToOne(mappedBy = "aPackage")
  Course course;


}
