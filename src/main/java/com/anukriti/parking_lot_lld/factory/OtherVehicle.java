package com.anukriti.parking_lot_lld.factory;

import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.ParkingFeeStrategy;

public class OtherVehicle extends Vehicle{
    public OtherVehicle(String licensePlate, VehicleType vehicleType, ParkingFeeStrategy feeStrategy) {
        super(licensePlate, vehicleType, feeStrategy);
    }
}
