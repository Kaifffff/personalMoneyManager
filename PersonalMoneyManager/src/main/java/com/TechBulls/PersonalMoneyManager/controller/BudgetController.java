package com.TechBulls.PersonalMoneyManager.controller;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.BudgetRequest;
import com.TechBulls.PersonalMoneyManager.dto.BudgetResponse;
import com.TechBulls.PersonalMoneyManager.dto.BudgetUsageResponse;
import com.TechBulls.PersonalMoneyManager.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.Collections;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/budgets")
@CrossOrigin(origins = "http://localhost:5173")
public class BudgetController {
    private final BudgetService budgetService;

    @PostMapping()
    public ResponseEntity<BudgetResponse> createBudget(@Valid  @RequestBody BudgetRequest budgetRequest, Authentication authentication){
        User user  = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(budgetService.createBudget(budgetRequest , user.getId()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetResponse> updateBudget(@Valid @PathVariable Long id,@RequestBody BudgetRequest budgetRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(budgetService.updateBudget(id ,user.getId() ,budgetRequest));
    }

    @GetMapping()
    public ResponseEntity<List<BudgetResponse>> getBudgets(@Valid @DateTimeFormat(pattern = "yyyy-MM") YearMonth month , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(budgetService.getBudgets(user.getId(), month));
    }

    @GetMapping("/usage")
    public ResponseEntity<List<BudgetUsageResponse>> getBudgetUsage(@Valid @DateTimeFormat(pattern = "yyyy-MM") YearMonth month , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(budgetService.getBudgetUsage(user.getId() , month));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBudget(@PathVariable Long id , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(budgetService.deleteBudget(id , userId));
    }
}
