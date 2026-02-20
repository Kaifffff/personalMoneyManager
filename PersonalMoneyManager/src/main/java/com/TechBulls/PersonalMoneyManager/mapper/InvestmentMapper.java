package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.Investment;
import com.TechBulls.PersonalMoneyManager.dto.InvestmentResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class InvestmentMapper {
    public InvestmentResponse toResponse(Investment investment , BigDecimal gainOrLoss){
        return InvestmentResponse.builder()
                .id(investment.getId())
                .type(investment.getType())
                .investedAmount(investment.getInvestedAmount())
                .currentValue(investment.getCurrentValue())
                .investmentDate(investment.getInvestmentDate())
                .gainOrLoss(gainOrLoss)
                .createdAt(investment.getCreatedAt())
                .build();
    }
}
