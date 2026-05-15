package com.anukriti.parking_lot_lld.factory;

import com.anukriti.parking_lot_lld.model.common_enums.DurationType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.ParkingFeeStrategy;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public abstract class Vehicle {
    @Getter
    private String licensePlate;
    @Getter
    private VehicleType vehicleType;
    private ParkingFeeStrategy feeStrategy;

    public double calculateFee(int duration, DurationType type){
        return feeStrategy.calculateFee(vehicleType, duration, type);
    }
}
