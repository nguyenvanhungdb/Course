package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ReactionStatus;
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
@Table(name = "reports")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String type;
     String reason;
     ReactionStatus status;
     LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User userReportedId;

    @OneToOne
    @JoinColumn(name = "target_id")
     User targetId;
}
