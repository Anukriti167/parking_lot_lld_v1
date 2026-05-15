package com.anukriti.parking_lot_lld.strategy.fare_strategy;

import com.anukriti.parking_lot_lld.model.common_enums.DurationType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;

public interface ParkingFeeStrategy {
    double calculateFee(VehicleType vehicleType, int duration, DurationType durationType);
}
