package com.TechBulls.PersonalMoneyManager.controller;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.SavingsGoalsRequest;
import com.TechBulls.PersonalMoneyManager.dto.SavingsGoalsResponse;
import com.TechBulls.PersonalMoneyManager.service.SavingsGoalsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/savings-goals")
@CrossOrigin(origins = "http://localhost:5173")
public class SavingsGoalsController {
    private final SavingsGoalsService savingsGoalsService;

    @PostMapping()
    public ResponseEntity<SavingsGoalsResponse> createSavingsGoals(@Valid  @RequestBody SavingsGoalsRequest savingsGoalsRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(savingsGoalsService.createSavingsGoal( userId ,savingsGoalsRequest));
    }

//    @GetMapping()
//    public ResponseEntity<List<SavingsGoalsResponse>> getSavingsGoals(){
//        return ResponseEntity.ok(savingsGoalsService.getSavingsGoals());
//    }

    @GetMapping()
    public ResponseEntity<List<SavingsGoalsResponse>> getSavingsGoalsByUserId(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(savingsGoalsService.getSavingsGoalsByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SavingsGoalsResponse> updateSavingsGoal(@Valid @PathVariable Long id , @RequestBody SavingsGoalsRequest savingsGoalsRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(savingsGoalsService.updateSavingsGoals(id ,userId ,savingsGoalsRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSavingsGoals(@PathVariable Long id , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(savingsGoalsService.deleteSavingsGoals(id , userId));
    }
}
