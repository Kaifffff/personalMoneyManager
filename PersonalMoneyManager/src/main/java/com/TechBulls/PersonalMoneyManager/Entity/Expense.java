package com.TechBulls.PersonalMoneyManager.Entity;

import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import com.TechBulls.PersonalMoneyManager.enums.PaymentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "expenses")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;
    @Column(nullable = false)
    private BigDecimal amount;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CategoryType category;
    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;
    @Column(name = "payment_method" , nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentType paymentMethod;
    private String description;
    @CreationTimestamp
    private Timestamp createdAt;
    @UpdateTimestamp
    private Timestamp updatedAt;
}
