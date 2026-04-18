package com.LowLevelDesign.questions.chainOfResponsibility.atm;

public class Main {
    public static void main(String[] args) {

        MoneyHandler hundredHandler = new HundredHandler(20, null);
        MoneyHandler fiveHundredHandler = new FiveHundredHandler(5, hundredHandler);
        MoneyHandler thousandHandler = new ThousandHandler(3, fiveHundredHandler);

        int amountToWithdraw = 4000;

        System.out.println("\nDispensing amount: ₹" + amountToWithdraw);
        thousandHandler.dispense(amountToWithdraw);
    }
}
