package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "bug_reports")
public class BugReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String functionError;
     String message;
     String url;
     String fileUrl;
     String fileName;
     String fileType;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;
}
