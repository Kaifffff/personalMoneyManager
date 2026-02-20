package com.TechBulls.PersonalMoneyManager.controller;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseRequest;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseResponse;
import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import com.TechBulls.PersonalMoneyManager.repository.ExpenseRepository;
import com.TechBulls.PersonalMoneyManager.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/expenses")
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {
    private final ExpenseService expenseService;
    private final ExpenseRepository expenseRepository;

    @PostMapping()
    public ResponseEntity<ExpenseResponse> createExpense(@Valid  @RequestBody ExpenseRequest expenseRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(expenseService.createExpense(expenseRequest , user.getId()));
    }

//    @GetMapping()
//    public ResponseEntity<List<ExpenseResponse>> getExpenses(){
//        return ResponseEntity.ok(expenseService.getExpenses());
//    }

    @GetMapping()
    public ResponseEntity<List<ExpenseResponse>> getExpensesByUserId(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.getExpensesByUserId(userId));
    }

    @GetMapping("/category")
    public ResponseEntity<List<ExpenseResponse>> getAllByCategory(@Valid @RequestParam CategoryType category , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.getAllByCategory(category , userId));
    }

    @GetMapping("/fromDate")
    public ResponseEntity<List<ExpenseResponse>> getAllFromDate( @Valid @RequestParam String expenseStartDate , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.getAllFromDate(userId ,expenseStartDate));
    }

    @GetMapping("/fromDateToDate")
    public ResponseEntity<List<ExpenseResponse>> getAllFromDateToDate(@Valid @RequestParam String startDate , @RequestParam String endDate , Authentication authentication){
        User user =(User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.getAllFromDateToDate(userId ,startDate , endDate));
    }

    @GetMapping("/fromDateToDateAndCategory")
    public ResponseEntity<List<ExpenseResponse>> getAllFromDateToDateAndCategory(@Valid @RequestParam String startDate , @RequestParam String endDate , @RequestParam CategoryType category , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.getAllFromDateToDateAndCategory(startDate , endDate , category , userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(@Valid @PathVariable Long id , @RequestBody ExpenseRequest expenseRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.updateExpense(id ,userId, expenseRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(expenseService.deleteExpense(id , userId));
    }
}
