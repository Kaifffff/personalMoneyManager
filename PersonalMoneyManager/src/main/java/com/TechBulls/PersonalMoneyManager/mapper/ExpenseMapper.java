package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.Expense;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseResponse;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {

    public ExpenseResponse toResponse(Expense expense){
        return ExpenseResponse.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .category(expense.getCategory())
                .expenseDate(expense.getExpenseDate())
                .paymentMethod(expense.getPaymentMethod())
                .description(expense.getDescription())
                .createdAt(expense.getCreatedAt())
                .build();
    }
}
