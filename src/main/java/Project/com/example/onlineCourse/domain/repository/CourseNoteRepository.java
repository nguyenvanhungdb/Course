package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CourseNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseNoteRepository extends JpaRepository<CourseNote, Long> {
}
