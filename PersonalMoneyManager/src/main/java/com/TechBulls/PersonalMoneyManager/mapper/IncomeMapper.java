package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.Income;
import com.TechBulls.PersonalMoneyManager.dto.IncomeResponse;
import org.springframework.stereotype.Component;

@Component
public class IncomeMapper {
    public IncomeResponse toResponse(Income income){
        return IncomeResponse.builder()
                .id(income.getId())
                .amount(income.getAmount())
                .source(income.getSource())
                .incomeDate(income.getIncomeDate())
                .createdAt(income.getCreatedAt())
                .build();
    }
}
