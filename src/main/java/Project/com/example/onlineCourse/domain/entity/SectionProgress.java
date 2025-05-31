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
@Table(name = "section_progress")
public class SectionProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     int onboardSection;
     int progress;
     int isCompleted;
     LocalDateTime completedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;

    @OneToOne
    @JoinColumn(name = "course_id")
     Course course;

    @ManyToOne
    @JoinColumn(name = "section_id")
     Section section;
}
