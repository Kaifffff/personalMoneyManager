package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.boot.jaxb.hbm.internal.CacheAccessTypeConverter;

import java.math.BigDecimal;
import java.time.YearMonth;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetUsageResponse {
    private Long id;
    private CategoryType category;
    private YearMonth budgetMonth;
    private BigDecimal budget;
    private BigDecimal spent;
    private boolean exceeded;
}
