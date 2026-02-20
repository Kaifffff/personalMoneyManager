package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.SavingsGoals;
import com.TechBulls.PersonalMoneyManager.dto.SavingsGoalsResponse;
import org.springframework.stereotype.Component;

@Component
public class SavingsGoalsMapper {
    public SavingsGoalsResponse toResponse(SavingsGoals savingsGoals){
        return SavingsGoalsResponse.builder()
                .id(savingsGoals.getId())
                .name(savingsGoals.getName())
                .targetAmount(savingsGoals.getTargetAmount())
                .currentAmount(savingsGoals.getCurrentAmount())
                .deadline(savingsGoals.getDeadline())
                .status(savingsGoals.getStatus())
                .createdAt(savingsGoals.getCreatedAt())
                .build();
    }
}
