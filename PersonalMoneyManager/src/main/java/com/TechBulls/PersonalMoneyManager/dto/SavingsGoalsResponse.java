package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.GoalStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavingsGoalsResponse {
    private Long id;
    private String name;
    private BigDecimal targetAmount;
    private BigDecimal currentAmount;
    private BigDecimal progress;
    private LocalDate deadline;
    private GoalStatus status;
    private LocalDateTime createdAt;
}
