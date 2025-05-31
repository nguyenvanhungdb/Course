package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.PaymentRequestStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "payment_requests")
public class PaymentRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     BigDecimal amount;
     String description;
     String qrImageUrl;
     PaymentRequestStatus status;
     LocalDateTime createdAt;
     LocalDateTime expiredAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;
}
