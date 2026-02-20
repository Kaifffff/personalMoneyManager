package com.TechBulls.PersonalMoneyManager.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashBoardResponse {
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netSavings;
    private List<BudgetUsageResponse> budgets;
    private List<SavingsGoalsResponse> savingsGoals;
    private List<RecentActivityResponse> recentActivities;
}
