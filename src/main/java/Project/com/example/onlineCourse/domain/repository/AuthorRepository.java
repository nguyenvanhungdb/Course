package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
  List<Author> findAllByCoursesAuthorsId(Long courseId);

  boolean existsByUser_Id(Long senderId);
}
