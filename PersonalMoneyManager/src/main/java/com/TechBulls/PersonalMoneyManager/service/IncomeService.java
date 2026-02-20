package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.Entity.Income;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.IncomeRequest;
import com.TechBulls.PersonalMoneyManager.dto.IncomeResponse;
import com.TechBulls.PersonalMoneyManager.exception.IncomeNotFoundException;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.IncomeMapper;
import com.TechBulls.PersonalMoneyManager.repository.IncomeRepository;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncomeService {
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;
    private final IncomeMapper incomeMapper;

    public IncomeResponse createIncome(IncomeRequest incomeRequest , Long userId) {
            User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not Found"));
            Income income = incomeRepository.save(
              Income.builder()
                      .user(user)
                      .amount(incomeRequest.getAmount())
                      .incomeDate(incomeRequest.getIncomeDate())
                      .source(incomeRequest.getSource())
                      .build()
            );

            return incomeMapper.toResponse(income);

    }


    public List<IncomeResponse> getIncome() {
        return incomeRepository.findAll().stream().map(
                incomeMapper::toResponse
        ).toList();
    }

    public List<IncomeResponse> getIncomeByUserId(Long userId) {
        if(!incomeRepository.existsByUser_Id(userId)){
            throw new IncomeNotFoundException("Income Not Found For Current User");
        }
        return incomeRepository.findAllByUser_Id(userId).stream()
                .map(incomeMapper::toResponse).toList();
    }


    public IncomeResponse updateIncome(Long id, Long userId , IncomeRequest incomeRequest) {
        if(!incomeRepository.existsByIdAndUser_Id(id , userId)){
            throw new IncomeNotFoundException("Income not Found");
        }
        else{
            Income income = incomeRepository.findById(id).orElseThrow();
            income.setAmount(incomeRequest.getAmount());
            income.setSource(incomeRequest.getSource());
            income.setIncomeDate(incomeRequest.getIncomeDate());
            Income saved = incomeRepository.save(income);

            return incomeMapper.toResponse(saved);
        }
    }


    public String delete(Long id , Long userId) {
        if(!incomeRepository.existsByIdAndUser_Id(id , userId)){
            throw new IncomeNotFoundException("income Not found");
        }
        else{
            incomeRepository.deleteById(id);
            return "Income Deleted Successfully";
        }
    }



}
