package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.Investment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvestmentRepository extends JpaRepository<Investment, Long> {
    List<Investment> findByUser_Id(Long userId);
}
