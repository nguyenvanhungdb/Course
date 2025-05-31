package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.TransactionStatus;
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
@Setter
@Getter
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     BigDecimal amount;
     LocalDateTime transactionAt;
     String note;

     TransactionStatus status;

     Long paymentRequestId;
     Long bankTransactionId;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;
}
