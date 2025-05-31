package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "certificates")
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String name;

    @Lob
     Blob image;
     String fileName;
     String fileType;
     String downloadUrl;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;
     Long createdBy;
     Long updatedBy;

    @OneToOne
    @JoinColumn(name = "course_id")
     Course course;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;

    @ManyToOne
    @JoinColumn(name = "author_id")
     Author author;
}
