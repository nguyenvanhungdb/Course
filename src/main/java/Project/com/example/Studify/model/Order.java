package Project.com.example.Studify.model;

import Project.com.example.Studify.enums.OrderStatus;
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
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderCode;
    private BigDecimal paymentValue;
    private String paymentUnit; // don vi tien te
    private String note;
    private BigDecimal originPrice;
    private BigDecimal transactionFee;
    private BigDecimal discount;
    private OrderStatus orderStatusCode;
    private String orderStatusName;
    private LocalDateTime activatedAt;
    private LocalDateTime  createdAt;
    private LocalDateTime updatedAt;
    private Long createBy;
    private Long  updateBy;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


//    private Package packages;
}
