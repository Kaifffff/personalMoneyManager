package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.Entity.Investment;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.InvestmentRequest;
import com.TechBulls.PersonalMoneyManager.dto.InvestmentResponse;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.InvestmentMapper;
import com.TechBulls.PersonalMoneyManager.repository.InvestmentRepository;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvestmentService {
    private final InvestmentRepository investmentRepository;
    private final UserRepository userRepository;
    private final InvestmentMapper investmentMapper;

    public InvestmentResponse createInvestment(Long userId , InvestmentRequest investmentRequest) {
            User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not Found"));
            Investment investment = investmentRepository.save(
                    Investment.builder()
                            .user(user)
                            .type(investmentRequest.getType())
                            .investedAmount(investmentRequest.getInvestedAmount())
                            .currentValue(investmentRequest.getCurrentValue())
                            .investmentDate(investmentRequest.getInvestmentDate())
                            .build()
            );

            BigDecimal gainOrLoss =
                    investmentRequest.getCurrentValue()
                            .subtract(investmentRequest.getInvestedAmount());
            return investmentMapper.toResponse(investment , gainOrLoss);


    }


    public List<InvestmentResponse> getInvestment(Long userId) {
        boolean exist = userRepository.existsById(userId);
        if(!exist){
            throw new UserNotFoundException("User Not Found");
        }else{
            List<Investment> investments = investmentRepository.findByUser_Id(userId);
            List<InvestmentResponse> response = new ArrayList<>();
            for(Investment investment : investments){
                BigDecimal gainOrLoss =
                        investment.getCurrentValue()
                                .subtract(investment.getInvestedAmount());
                InvestmentResponse res = new InvestmentResponse();
                res.setId(investment.getId());
                res.setType(investment.getType());
                res.setInvestedAmount(investment.getInvestedAmount());
                res.setCurrentValue(investment.getCurrentValue());
                res.setInvestmentDate(investment.getInvestmentDate());
                res.setGainOrLoss(gainOrLoss);
                res.setCreatedAt(investment.getCreatedAt());
                response.add(res);

            }

            return response;
        }
    }


    public InvestmentResponse updateInvestment(InvestmentRequest investmentRequest, Long id , Long userId) {
        boolean exist = userRepository.existsById(userId);
        if(!exist){
            throw new UserNotFoundException("User Not Found For This Investment");
        }

        Investment investment = investmentRepository.findById(id).orElseThrow();

        investment.setType(investmentRequest.getType());
        investment.setInvestmentDate(investmentRequest.getInvestmentDate());
        investment.setInvestedAmount(investmentRequest.getInvestedAmount());
        investment.setCurrentValue(investmentRequest.getCurrentValue());

        Investment savedInvestment = investmentRepository.save(investment);

        BigDecimal gainOrLoss =
                investmentRequest.getCurrentValue()
                        .subtract(investmentRequest.getInvestedAmount());
        return investmentMapper.toResponse(investment , gainOrLoss);

    }
}
