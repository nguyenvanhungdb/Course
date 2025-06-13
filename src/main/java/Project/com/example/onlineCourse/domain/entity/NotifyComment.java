package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "notify_comments")
public class NotifyComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String text;
     String actionType;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "sender_id")
     User sender;

    @ManyToMany
    @JoinTable(
            name = "notify_comment_receivers",
            joinColumns = @JoinColumn(name = "notify_comment_id"),
            inverseJoinColumns = @JoinColumn(name = "receiver_id")
    )
     List<User> receivers;

}
