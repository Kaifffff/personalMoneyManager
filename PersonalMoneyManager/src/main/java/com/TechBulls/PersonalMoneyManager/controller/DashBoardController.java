package com.TechBulls.PersonalMoneyManager.controller;


import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.DashBoardResponse;
import com.TechBulls.PersonalMoneyManager.dto.RecentActivityResponse;
import com.TechBulls.PersonalMoneyManager.service.DashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashBoardController {

    private final DashBoardService dashBoardService;

    @GetMapping()
    public ResponseEntity<DashBoardResponse> dashBoard(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(dashBoardService.dashBoard(userId));
    }


    @GetMapping("/recentActivities")
    public ResponseEntity<List<RecentActivityResponse>> recentActivities(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        Long userId = user.getId();
        return ResponseEntity.ok(dashBoardService.recentActivities(userId));
    }
}
