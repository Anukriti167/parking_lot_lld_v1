package com.anukriti.parking_lot_lld.strategy.payment_strategy;

public class CashPayment implements PaymentStrategy{
    public CashPayment(double fee) {
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing cash payment of $" + amount);
    }
}
