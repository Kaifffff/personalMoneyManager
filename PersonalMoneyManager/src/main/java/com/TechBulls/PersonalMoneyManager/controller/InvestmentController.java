package com.TechBulls.PersonalMoneyManager.controller;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.InvestmentRequest;
import com.TechBulls.PersonalMoneyManager.dto.InvestmentResponse;
import com.TechBulls.PersonalMoneyManager.service.InvestmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/investments")
@CrossOrigin(origins = "http://localhost:5173")
public class InvestmentController {
    private final InvestmentService investmentService;

    @PostMapping()
    public ResponseEntity<InvestmentResponse> createInvestment(@Valid  @RequestBody InvestmentRequest investmentRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(investmentService.createInvestment(userId , investmentRequest));
    }

    @GetMapping()
    public ResponseEntity<List<InvestmentResponse>> getInvestment(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(investmentService.getInvestment(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentResponse> updateInvestment(@Valid @PathVariable Long id , @RequestBody InvestmentRequest investmentRequest , Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(investmentService.updateInvestment(investmentRequest , id , userId));
    }
}
