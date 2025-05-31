package Project.com.example.Studify.repository;

import Project.com.example.Studify.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
