package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.YearMonth;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetRequest {
    @NotNull(message = "Category is required")
    private CategoryType category;

    @NotNull(message = "Budget month is required")
    @JsonFormat(pattern = "yyyy-MM")
    private YearMonth budgetMonth;

    @NotNull(message = "Budget amount is required")
    @Positive(message = "Budget amount must be greater than zero")
    private BigDecimal amount;
}
