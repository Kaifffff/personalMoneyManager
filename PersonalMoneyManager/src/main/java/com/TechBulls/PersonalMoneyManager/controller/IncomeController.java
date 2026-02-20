package com.TechBulls.PersonalMoneyManager.controller;


import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.IncomeRequest;
import com.TechBulls.PersonalMoneyManager.dto.IncomeResponse;
import com.TechBulls.PersonalMoneyManager.service.IncomeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/income")
@CrossOrigin(origins = "http://localhost:5173")
public class IncomeController {
    private final IncomeService incomeService;

    @PostMapping()
    public ResponseEntity<IncomeResponse> createIncome(@Valid  @RequestBody IncomeRequest incomeRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();

        assert user != null;
        return ResponseEntity.ok(incomeService.createIncome(incomeRequest , user.getId()));
    }

    @GetMapping()
    public ResponseEntity<List<IncomeResponse>> getIncome(){
        return ResponseEntity.ok(incomeService.getIncome());
    }

    @GetMapping("/userId")
    public ResponseEntity<List<IncomeResponse>> getIncomeByUserId(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(incomeService.getIncomeByUserId(userId));

    }

    @PutMapping("/{id}")
    public ResponseEntity<IncomeResponse> updateIncome(@Valid @PathVariable Long id , @RequestBody IncomeRequest incomeRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(incomeService.updateIncome(id , userId , incomeRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncome(@PathVariable Long id , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(incomeService.delete(id , userId));
    }
}
