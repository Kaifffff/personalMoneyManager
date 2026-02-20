package com.TechBulls.PersonalMoneyManager.exception;

import com.TechBulls.PersonalMoneyManager.Entity.Budget;

public class BudgetNotFoundException extends RuntimeException{
    public BudgetNotFoundException(String message){
        super(message);
    }
}
