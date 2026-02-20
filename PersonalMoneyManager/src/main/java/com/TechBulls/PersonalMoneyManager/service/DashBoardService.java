package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.Entity.Budget;
import com.TechBulls.PersonalMoneyManager.Entity.Expense;
import com.TechBulls.PersonalMoneyManager.Entity.Income;
import com.TechBulls.PersonalMoneyManager.Entity.SavingsGoals;
import com.TechBulls.PersonalMoneyManager.dto.*;
import com.TechBulls.PersonalMoneyManager.enums.ActivityType;
import com.TechBulls.PersonalMoneyManager.enums.GoalStatus;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashBoardService {

    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;
    private final BudgetRepository budgetRepository;
    private final SavingsGoalsRepository savingsGoalsRepository;


    public DashBoardResponse dashBoard(Long userId) {
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException("User Not Found");
        }
        BigDecimal totalExpense = expenseRepository.findByUser_Id(userId)
                .stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalIncome = incomeRepository.findAllByUser_Id(userId)
                .stream()
                .map(Income::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netSavings = totalIncome.subtract(totalExpense);

        List<Budget> budget = budgetRepository.findTop5ByUser_IdOrderByCreatedAtDesc(userId);
        List<BudgetUsageResponse> budgetList  = new ArrayList<>();
        for (Budget budgets : budget) {

            BigDecimal spent =
                    expenseRepository.getTotalSpentByUserAndCategory(
                            userId,
                            budgets.getCategory()
                    );

            boolean exceeded = spent.compareTo(budgets.getAmount()) > 0;

            BudgetUsageResponse response = new BudgetUsageResponse();
            response.setId(budgets.getId());
            response.setCategory(budgets.getCategory());
            response.setBudget(budgets.getAmount());
            response.setBudgetMonth(budgets.getBudgetMonth());
            response.setSpent(spent);
            response.setExceeded(exceeded);

            budgetList.add(response);
        }

        List<SavingsGoals> goals =
                savingsGoalsRepository.findByUser_Id(userId);

        List<SavingsGoalsResponse> listResponse = new ArrayList<>();

        for (SavingsGoals goal : goals) {

            BigDecimal progress = BigDecimal.ZERO;

            if (goal.getTargetAmount() != null
                    && goal.getTargetAmount().compareTo(BigDecimal.ZERO) > 0) {

                progress = goal.getCurrentAmount()
                        .divide(goal.getTargetAmount(), 4, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100))
                        .setScale(2, RoundingMode.HALF_UP);
            }

            boolean completed = goal.getCurrentAmount()
                    .compareTo(goal.getTargetAmount()) >= 0;


            SavingsGoalsResponse response = new SavingsGoalsResponse();
            response.setId(goal.getId());
            response.setName(goal.getName());
            response.setTargetAmount(goal.getTargetAmount());
            response.setCurrentAmount(goal.getCurrentAmount());
            response.setProgress(progress);
            response.setDeadline(goal.getDeadline());
            if (completed) {
                response.setStatus(GoalStatus.COMPLETED);
            } else {
                response.setStatus(GoalStatus.ACTIVE);
            }
            response.setCreatedAt(goal.getCreatedAt());
            listResponse.add(response);
        }

        List<RecentActivityResponse> activities = new ArrayList<>();
        List<Expense> expenses =
                expenseRepository.findTop5ByUser_IdOrderByCreatedAtDesc(userId);

        for (Expense ex : expenses) {
            RecentActivityResponse res = new RecentActivityResponse();
            res.setType(ActivityType.EXPENSE);
            res.setTitle(String.valueOf(ex.getCategory()));
            res.setAmount(ex.getAmount());
            res.setDate(ex.getExpenseDate());
            activities.add(res);
        }

        List<Income> incomes =
                incomeRepository.findTop5ByUser_IdOrderByCreatedAtDesc(userId);

        for (Income inc : incomes) {
            RecentActivityResponse res = new RecentActivityResponse();
            res.setType(ActivityType.INCOME);
            res.setTitle(inc.getSource());
            res.setAmount(inc.getAmount());
            res.setDate(inc.getIncomeDate());
            activities.add(res);
        }
        // sort latest first
        activities.sort((a, b) -> b.getDate().compareTo(a.getDate()));



        return DashBoardResponse.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpense)
                .netSavings(netSavings)
                .budgets(budgetList)
                .savingsGoals(listResponse)
                .recentActivities(activities.stream().limit(5).toList())
                .build();

    }

    public List<RecentActivityResponse> recentActivities(Long userId) {
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException("User Not Found");
        }
        List<RecentActivityResponse> activities = new ArrayList<>();

        List<Expense> expenses =
                expenseRepository.findTop5ByUser_IdOrderByCreatedAtDesc(userId);

        for (Expense ex : expenses) {
            RecentActivityResponse res = new RecentActivityResponse();
            res.setType(ActivityType.EXPENSE);
            res.setTitle(String.valueOf(ex.getCategory()));
            res.setAmount(ex.getAmount());
            res.setDate(ex.getExpenseDate());
            activities.add(res);
        }

        List<Income> incomes =
                incomeRepository.findTop5ByUser_IdOrderByCreatedAtDesc(userId);

        for (Income inc : incomes) {
            RecentActivityResponse res = new RecentActivityResponse();
            res.setType(ActivityType.INCOME);
            res.setTitle(inc.getSource());
            res.setAmount(inc.getAmount());
            res.setDate(inc.getIncomeDate());
            activities.add(res);
        }
        // sort latest first
        activities.sort((a, b) -> b.getDate().compareTo(a.getDate()));

        // limit to 5 records
        return activities.stream().limit(5).toList();
    }
}