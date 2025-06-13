package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "packages")
public class Package {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String name;
     String description;
     LocalDateTime createdAt;
     LocalDateTime updatedAt;
     int isVip;

    @ManyToMany(mappedBy = "packages", cascade = CascadeType.ALL)
     List<User> users;

    @OneToOne(mappedBy = "aPackage")
     Course course;


}
