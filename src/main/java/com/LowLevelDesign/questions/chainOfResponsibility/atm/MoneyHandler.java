package com.LowLevelDesign.questions.chainOfResponsibility.atm;

public abstract class MoneyHandler {

    protected MoneyHandler nextCurr;

    protected MoneyHandler(MoneyHandler next){
        nextCurr = next;
    }

    public abstract void dispense(int remainingAmount);
}
