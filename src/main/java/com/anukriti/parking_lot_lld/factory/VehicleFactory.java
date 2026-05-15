package com.anukriti.parking_lot_lld.factory;

import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.ParkingFeeStrategy;

public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String licensePlate, ParkingFeeStrategy feeStrategy){
        switch (type){
            case BIKE:
                return new BikeVehicle(licensePlate, VehicleType.BIKE, feeStrategy);
            case CAR:
                return new CarVehicle(licensePlate, VehicleType.CAR, feeStrategy);
            case OTHER:
                return new OtherVehicle(licensePlate, VehicleType.OTHER, feeStrategy);
            default:
                throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
