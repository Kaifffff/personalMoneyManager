package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.Budget;
import com.TechBulls.PersonalMoneyManager.dto.BudgetResponse;
import org.springframework.stereotype.Component;

@Component
public class BudgetMapper {
    public BudgetResponse toResponse(Budget budget){
        return BudgetResponse.builder()
                .Id(budget.getId())
                .amount(budget.getAmount())
                .category(budget.getCategory())
                .budgetMonth(budget.getBudgetMonth())
                .build();
    }
}
