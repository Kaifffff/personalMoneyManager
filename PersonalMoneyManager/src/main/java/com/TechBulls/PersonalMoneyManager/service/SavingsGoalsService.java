package com.TechBulls.PersonalMoneyManager.service;


import com.TechBulls.PersonalMoneyManager.enums.GoalStatus;
import com.TechBulls.PersonalMoneyManager.Entity.SavingsGoals;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.SavingsGoalsRequest;
import com.TechBulls.PersonalMoneyManager.dto.SavingsGoalsResponse;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.SavingsGoalsMapper;
import com.TechBulls.PersonalMoneyManager.repository.SavingsGoalsRepository;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SavingsGoalsService {
    private final SavingsGoalsRepository savingsGoalsRepository;
    private final UserRepository userRepository;
    private final SavingsGoalsMapper savingsGoalsMapper;


    public SavingsGoalsResponse createSavingsGoal(Long userId ,SavingsGoalsRequest savingsGoalsRequest) {
            User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not Found"));
            SavingsGoals savingsGoals = savingsGoalsRepository.save(
                    SavingsGoals.builder()
                            .user(user)
                            .name(savingsGoalsRequest.getName())
                            .targetAmount(savingsGoalsRequest.getTargetAmount())
                            .currentAmount(savingsGoalsRequest.getCurrentAmount())
                            .status(GoalStatus.ACTIVE)
                            .deadline(savingsGoalsRequest.getDeadline())
                            .build()
            );

            return savingsGoalsMapper.toResponse(savingsGoals);

    }


//    public List<SavingsGoalsResponse> getSavingsGoals() {
//        List<SavingsGoals> goals =
//                savingsGoalsRepository.findAll();
//        List<SavingsGoalsResponse> ListResponse = new ArrayList<>();
//
//        for (SavingsGoals goal : goals) {
//
//            BigDecimal progress = BigDecimal.ZERO;
//
//            if (goal.getTargetAmount() != null
//                    && goal.getTargetAmount().compareTo(BigDecimal.ZERO) > 0) {
//
//                progress = goal.getCurrentAmount()
//                        .divide(goal.getTargetAmount(), 4, RoundingMode.HALF_UP)
//                        .multiply(BigDecimal.valueOf(100))
//                        .setScale(2, RoundingMode.HALF_UP);
//            }
//
//            boolean completed = goal.getCurrentAmount()
//                    .compareTo(goal.getTargetAmount()) >= 0;
//
//
//            SavingsGoalsResponse response = new SavingsGoalsResponse();
//            response.setId(goal.getId());
//            response.setName(goal.getName());
//            response.setTargetAmount(goal.getTargetAmount());
//            response.setCurrentAmount(goal.getCurrentAmount());
//            response.setProgress(progress);
//            response.setDeadline(goal.getDeadline());
//            if (completed) {
//                response.setStatus(GoalStatus.COMPLETED);
//            } else {
//                response.setStatus(GoalStatus.ACTIVE);
//            }
//            response.setCreatedAt(goal.getCreatedAt());
//            ListResponse.add(response);
//        }
//        return ListResponse;
//    }


    public List<SavingsGoalsResponse> getSavingsGoalsByUserId(Long userId) {
        boolean exist = savingsGoalsRepository.existsByUser_Id(userId);
        if(!exist){
            throw new UserNotFoundException("User Not Found");
        }else {

            List<SavingsGoals> goals =
                    savingsGoalsRepository.findByUser_Id(userId);

            List<SavingsGoalsResponse> ListResponse = new ArrayList<>();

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
                ListResponse.add(response);
            }
            return ListResponse;
        }
    }

    public SavingsGoalsResponse updateSavingsGoals(Long id, Long userId , SavingsGoalsRequest savingsGoalsRequest) {
        boolean exist = savingsGoalsRepository.existsByIdAndUser_Id(id , userId);
        if(!exist){
            throw new UserNotFoundException("User Not Found");
        }else{
            SavingsGoals savings = savingsGoalsRepository.findById(id).orElseThrow();

            boolean completed = savings.getCurrentAmount()
                    .compareTo(savings.getTargetAmount()) >= 0;

            savings.setName(savingsGoalsRequest.getName());
            savings.setTargetAmount(savingsGoalsRequest.getTargetAmount());
            savings.setCurrentAmount(savingsGoalsRequest.getCurrentAmount());
            savings.setDeadline(savingsGoalsRequest.getDeadline());
            if (completed) {
                savings.setStatus(GoalStatus.COMPLETED);
            } else {
                savings.setStatus(GoalStatus.ACTIVE);
            }
            SavingsGoals savedGoals = savingsGoalsRepository.save(savings);

            return savingsGoalsMapper.toResponse(savedGoals);
        }
    }


    public String deleteSavingsGoals(Long id, Long userId) {
        if(!savingsGoalsRepository.existsByIdAndUser_Id(id , userId)){
            throw new UserNotFoundException("User Not Found For This Savings Goals");
        }
        savingsGoalsRepository.deleteById(id);
        return "Savings Goals Deleted Successfully";
    }
}
