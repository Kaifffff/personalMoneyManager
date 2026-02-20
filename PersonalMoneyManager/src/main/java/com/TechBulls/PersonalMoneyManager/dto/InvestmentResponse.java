package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.InvestmentType;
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
public class InvestmentResponse {
    private Long id;
    private InvestmentType type;
    private BigDecimal investedAmount;
    private BigDecimal currentValue;
    private LocalDate investmentDate;
    private BigDecimal gainOrLoss;
    private LocalDateTime createdAt;
}
