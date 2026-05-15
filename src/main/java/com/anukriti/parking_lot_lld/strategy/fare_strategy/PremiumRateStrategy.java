package com.anukriti.parking_lot_lld.strategy.fare_strategy;

import com.anukriti.parking_lot_lld.model.common_enums.DurationType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;

public class PremiumRateStrategy implements ParkingFeeStrategy{
    @Override
    public double calculateFee(VehicleType vehicleType, int duration, DurationType durationType) {
        switch (vehicleType) {
            case CAR:
                return durationType == DurationType.HOURS
                        ? duration * 15.0
                        : duration * 15.0 * 24;
            case BIKE:
                return durationType == DurationType.HOURS
                        ? duration * 8.0
                        : duration * 8.0 * 24;
            case AUTO:
                return durationType == DurationType.HOURS
                        ? duration * 12.0
                        : duration * 12.0 * 24;
            default:
                return durationType == DurationType.HOURS
                        ? duration * 20.0
                        : duration * 20.0 * 24;
        }
    }
}
