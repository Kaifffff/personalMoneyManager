package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.Entity.Budget;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.BudgetRequest;
import com.TechBulls.PersonalMoneyManager.dto.BudgetResponse;
import com.TechBulls.PersonalMoneyManager.dto.BudgetUsageResponse;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.BudgetMapper;
import com.TechBulls.PersonalMoneyManager.repository.BudgetRepository;
import com.TechBulls.PersonalMoneyManager.repository.ExpenseRepository;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;
    private final BudgetMapper budgetMapper;

    public BudgetResponse createBudget(BudgetRequest budgetRequest , Long userId) {

        Boolean exist = budgetRepository.existsByUserIdAndCategoryAndBudgetMonth(userId , budgetRequest.getCategory() , budgetRequest.getBudgetMonth());
        if(exist){
            throw new IllegalArgumentException("Budget already exists for this category and month");
        }else{

            User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not Found"));
            Budget budget = budgetRepository.save(
              Budget.builder()
                      .user(user)
                      .amount(budgetRequest.getAmount())
                      .budgetMonth(budgetRequest.getBudgetMonth())
                      .category(budgetRequest.getCategory())
                      .build()
            );

            return budgetMapper.toResponse(budget);
        }
    }

    public List<BudgetResponse> getBudgets(Long userId, YearMonth month) {
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException("User Not Found");
        }else{
            List<Budget> budget = budgetRepository.findByUserIdAndBudgetMonth(userId , month);
            return budget.stream().map(
                    budgetMapper::toResponse
            ).toList();
        }
    }


    public List<BudgetUsageResponse> getBudgetUsage(Long userId, YearMonth month) {

        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();

        List<Budget> budgets =
                budgetRepository.findByUserIdAndBudgetMonth(userId, month);

        List<BudgetUsageResponse> responseList = new ArrayList<>();

        for (Budget budget : budgets) {

            BigDecimal spent =
                    expenseRepository.getTotalSpentForCategoryAndMonth(
                            userId,
                            budget.getCategory(),
                            startDate,
                            endDate
                    );

            boolean exceeded = spent.compareTo(budget.getAmount()) > 0;

            BudgetUsageResponse response = new BudgetUsageResponse();
            response.setId(budget.getId());
            response.setCategory(budget.getCategory());
            response.setBudget(budget.getAmount());
            response.setBudgetMonth(budget.getBudgetMonth());
            response.setSpent(spent);
            response.setExceeded(exceeded);

            responseList.add(response);
        }

        return responseList;
    }

    public BudgetResponse updateBudget(Long id , Long userId ,BudgetRequest budgetRequest) {
        boolean exist = budgetRepository.existsByIdAndUserId(id , userId);
        if(!exist){
            throw new UserNotFoundException("User Not Found with budget");
        }else{
            Budget budget = budgetRepository.findById(id).orElseThrow();

            budget.setBudgetMonth(budgetRequest.getBudgetMonth());
            budget.setAmount(budgetRequest.getAmount());
            budget.setCategory(budgetRequest.getCategory());
            Budget savedBudget = budgetRepository.save(budget);

            return budgetMapper.toResponse(savedBudget);
        }
    }


    public String deleteBudget(Long id, Long userId) {
        if(!budgetRepository.existsByIdAndUserId(id , userId)){
            throw new UserNotFoundException("User Not Found For This Budget");
        }

        budgetRepository.deleteById(id);
        return "Budget Deleted Successfully";
    }
}

