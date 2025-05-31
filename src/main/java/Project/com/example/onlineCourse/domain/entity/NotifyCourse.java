package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "notify_courses")
public class NotifyCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;

    @Lob
     Blob avatar;
     String title;
     String text;

    @ManyToOne
    @JoinColumn(name = "author_id")
     Author author;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;
}
