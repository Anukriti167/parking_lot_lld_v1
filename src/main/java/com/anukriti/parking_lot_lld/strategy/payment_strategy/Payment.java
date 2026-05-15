package com.anukriti.parking_lot_lld.strategy.payment_strategy;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Payment {
    private double amount;
    private PaymentStrategy paymentStrategy;

    public void processPayment(){
        if (amount > 0){
            paymentStrategy.processPayment(amount);
        }else{
            System.out.println("Invalid payment amount");
        }
    }
}
