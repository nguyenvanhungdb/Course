package Project.com.example.Studify.model;

import Project.com.example.Studify.enums.TransactionStatus;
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
    private Long id;
    private BigDecimal amount;
    private LocalDateTime transactionAt;
    private String note;

    private TransactionStatus status;

    private Long paymentRequestId;
    private Long bankTransactionId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
