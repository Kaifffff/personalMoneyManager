package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.YearMonth;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetResponse {
    private Long Id;
    private CategoryType category;
    private YearMonth budgetMonth;
    private BigDecimal amount;
}
