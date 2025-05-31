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
@Table(name = "video_segments")
public class VideoSegment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String name;
     LocalDateTime beginAt;
     LocalDateTime endAt;

    @ManyToOne
    @JoinColumn(name = "lec_video_id")
     LectureVideo lectureVideo;
}
