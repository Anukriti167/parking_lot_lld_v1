package com.anukriti.parking_lot_lld.model.parking_spot;

import com.anukriti.parking_lot_lld.factory.Vehicle;
import com.anukriti.parking_lot_lld.model.common_enums.ParkingSpotType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;
import lombok.Getter;

@Getter
public abstract class ParkingSpot {
    private int spotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;
    private ParkingSpotType spotType;

    public ParkingSpot(int spotNumber, ParkingSpotType spotType){
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.spotType = spotType;
    }

    public abstract boolean canParkVehicle(Vehicle vehicle);

    public void parkVehicle(Vehicle vehicle){
        if(isOccupied){
            throw new IllegalStateException("Spot is already occupied");
        }

        if(!canParkVehicle(vehicle)){
            throw new IllegalArgumentException("This spot is not suitable for" + vehicle.getVehicleType());
        }
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void vacate(){
        if (!isOccupied){
            throw new IllegalStateException("Spot is already vacant");
        }
        this.vehicle = null;
        this.isOccupied = false;
    }
}
