package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.Entity.Expense;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseRequest;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseResponse;
import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import com.TechBulls.PersonalMoneyManager.exception.ExpenseNotFoundException;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.ExpenseMapper;
import com.TechBulls.PersonalMoneyManager.repository.ExpenseRepository;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;
    private final UserRepository userRepository;


    public ExpenseResponse createExpense(ExpenseRequest expenseRequest , Long userId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not Found"));
            Expense savedExpense = expenseRepository.save(
                    Expense.builder()
                            .user(user)
                            .amount(expenseRequest.getAmount())
                            .category(expenseRequest.getCategory())
                            .expenseDate(expenseRequest.getExpenseDate())
                            .paymentMethod(expenseRequest.getPaymentMethod())
                            .description(expenseRequest.getDescription())
                            .build());

            return expenseMapper.toResponse(savedExpense);

    }

//
//    public List<ExpenseResponse> getExpenses() {
//        return expenseRepository.findAllByOrderByExpenseDateDesc().stream()
//                .map(expenseMapper::toResponse
//                ).toList();
//    }


    public List<ExpenseResponse> getExpensesByUserId(Long userId) {
        if(!expenseRepository.existsByUser_Id(userId)){
            throw new ExpenseNotFoundException("Expenses Not Found For Current User");
        }

        return expenseRepository.findAllByUser_IdOrderByExpenseDateDesc(userId).stream()
                .map(expenseMapper::toResponse)
                .toList();

    }


    public ExpenseResponse updateExpense(Long id, Long userId , ExpenseRequest expenseRequest) {
        if(!expenseRepository.existsByIdAndUser_Id(id , userId)){
            throw new ExpenseNotFoundException("Expense Not Found For Current User");
        }else{
            Expense expense = expenseRepository.findById(id).orElseThrow();
            expense.setAmount(expenseRequest.getAmount());
            expense.setExpenseDate(expenseRequest.getExpenseDate());
            expense.setCategory(expenseRequest.getCategory());
            expense.setPaymentMethod(expenseRequest.getPaymentMethod());
            expense.setDescription(expenseRequest.getDescription());
            Expense savedExpense = expenseRepository.save(expense);

            return expenseMapper.toResponse(savedExpense);
        }
    }


    public String deleteExpense(Long id , Long userId) {
        if(!expenseRepository.existsByIdAndUser_Id(id , userId)){
            throw new ExpenseNotFoundException("Expense Not Found");
        }else{
            expenseRepository.deleteById(id);
            return "Expense Deleted Successfully";
        }
    }

    public List<ExpenseResponse> getAllByCategory(CategoryType category , Long userId) {
        return expenseRepository.findAllByUser_IdAndCategory(userId, category).stream()
                .map(expenseMapper::toResponse
                ).toList();
    }


    public List<ExpenseResponse> getAllFromDate(Long userId , String expenseStartDate) {
        LocalDate startDate = LocalDate.parse(expenseStartDate);
        LocalDate endDate = LocalDate.now();

        return expenseRepository.findByUser_IdAndExpenseDateBetweenOrderByExpenseDateDesc(userId ,startDate , endDate)
                .stream().map(
                        expenseMapper::toResponse
                ).toList();
    }

    public List<ExpenseResponse> getAllFromDateToDate(Long userId ,String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        if(!expenseRepository.existsByUser_Id(userId)){
            throw new ExpenseNotFoundException("Expenses Not Found For Current User");
        }

        return expenseRepository.findByUser_IdAndExpenseDateBetweenOrderByExpenseDateDesc(userId , start , end)
                .stream().map(
                        expenseMapper::toResponse
                ).toList();
    }

    public List<ExpenseResponse> getAllFromDateToDateAndCategory(String startDate, String endDate, CategoryType category, Long userId) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        if(!expenseRepository.existsByUser_Id(userId)){
            throw new ExpenseNotFoundException("Expenses Not Found For Current User");
        }

        return expenseRepository.findByUser_IdAndCategoryAndExpenseDateBetweenOrderByExpenseDateDesc(
                userId, category, start, end
        ).stream().map(
                expenseMapper::toResponse
        ).toList();

    }
}
