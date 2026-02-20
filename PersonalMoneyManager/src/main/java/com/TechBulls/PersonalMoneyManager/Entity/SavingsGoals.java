package com.TechBulls.PersonalMoneyManager.Entity;

import com.TechBulls.PersonalMoneyManager.enums.GoalStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "savings_goals")
public class SavingsGoals{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;
    private String name;
    @Column(name = "target_amount")
    private BigDecimal targetAmount;
    @Column(name = "current_amount")
    private BigDecimal currentAmount;
    private LocalDate deadline;
    @Enumerated(EnumType.STRING)
    private GoalStatus status;
    @CreationTimestamp
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
