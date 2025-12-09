package Project.com.example.onlineCourse.application.dto.request.province;

import Project.com.example.onlineCourse.domain.entity.District;
import Project.com.example.onlineCourse.domain.entity.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class ProvinceRequest {

  @NotBlank
  @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
  String name;

  @Min(1)
  @Max(2)
  Long gsoId;

  List<User> user;

  @OneToMany(mappedBy = "provinces", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  List<District> districts;
}
