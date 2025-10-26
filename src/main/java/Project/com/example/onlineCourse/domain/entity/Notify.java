package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.ActionNotify;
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
@Table(name = "notifys")
public class Notify {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String title;
  String text;
  ActionNotify actionType;
  String avatar;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;

  @ManyToOne
  @JoinColumn(name = "sender_id")
  User sender;

  @OneToMany(mappedBy = "notify", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<NotifyUser> receiverIds;

}
