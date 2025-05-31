package Project.com.example.onlineCourse.domain.entity;

import Project.com.example.onlineCourse.domain.enums.OrderStatus;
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
     Long id;
     String orderCode;
     BigDecimal paymentValue;
     String paymentUnit; // don vi tien te
     String note;
     BigDecimal originPrice;
     BigDecimal transactionFee;
     BigDecimal discount;
     OrderStatus orderStatusCode;
     String orderStatusName;
     LocalDateTime activatedAt;
     LocalDateTime  createdAt;
     LocalDateTime updatedAt;
     Long createBy;
     Long  updateBy;

    @ManyToOne
    @JoinColumn(name = "user_id")
     User user;


//     Package packages;
}
