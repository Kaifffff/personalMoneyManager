package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.InvestmentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestmentRequest {
    @NotNull(message = "Investment type is required")
    private InvestmentType type;

    @NotNull(message = "Invested amount is required")
    @Positive(message = "Invested amount must be greater than zero")
    private BigDecimal investedAmount;

    @NotNull(message = "Current value is required")
    @PositiveOrZero(message = "Current value cannot be negative")
    private BigDecimal currentValue;

    @NotNull(message = "Investment date is required")
    @PastOrPresent(message = "Investment date cannot be in the future")
    private LocalDate investmentDate;
}
