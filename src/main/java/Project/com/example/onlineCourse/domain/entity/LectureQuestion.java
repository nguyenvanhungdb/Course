package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "lecture_questions")
public class LectureQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String question;

    @Lob
     Blob image;
     String fileName;
     String fileType;
     String downloadUrl;
     int miniQuesCorrect;
     int limitTime;
     int duration;

   //  String status;

    @ManyToOne
    @JoinColumn(name = "section_id")
     Section section;

    @OneToMany(mappedBy = "lectureQuestion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<Answer> answers;

    @OneToMany(mappedBy = "lectureQuestion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
     List<LectureVideo> lectureVideos;
}
