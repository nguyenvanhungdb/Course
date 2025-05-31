package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "course_faqs")
public class CourseFaq {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String question;
     String answer;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;
     Long createdBy;
     Long updatedBy;

    @ManyToOne
    @JoinColumn(name = "course_id")
     Course course;

    @ManyToOne
    @JoinColumn(name = "author_id")
     Author author;
}
