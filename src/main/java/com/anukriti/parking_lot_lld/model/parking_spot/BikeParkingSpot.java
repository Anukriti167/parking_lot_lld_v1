package com.anukriti.parking_lot_lld.model.parking_spot;

import com.anukriti.parking_lot_lld.factory.Vehicle;
import com.anukriti.parking_lot_lld.model.common_enums.ParkingSpotType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;

public class BikeParkingSpot extends ParkingSpot{
    public BikeParkingSpot(int spotNumber, ParkingSpotType spotType) {
        super(spotNumber, spotType);
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.BIKE &&
                this.getSpotType() == ParkingSpotType.BIKE;
    }
}
