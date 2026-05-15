package com.anukriti.parking_lot_lld.service;

import com.anukriti.parking_lot_lld.factory.Vehicle;
import com.anukriti.parking_lot_lld.model.parking_spot.ParkingSpot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@AllArgsConstructor
public class ParkingLotService {
    private List<ParkingSpot> parkingSpots;

    //Method to find available spot based on vehicle type
    public ParkingSpot findAvailableSpot(Vehicle vehicle){
        for(ParkingSpot spot: parkingSpots){
            if(!spot.isOccupied() && spot.canParkVehicle(vehicle)){
                return spot;
            }
        }
        return null;
    }

    //Method to park vehicle
    public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot spot = findAvailableSpot(vehicle);
        if (spot != null){
            spot.parkVehicle(vehicle);
            System.out.println("Vehicle parked successfully in spot: " + spot.getSpotNumber());
            return spot;
        }
        System.out.println("No parking spots available for " + vehicle.getVehicleType() + "!");
        return null;
    }

    // Method to vacate a parking spot
    public void vacateSpot(ParkingSpot spot, Vehicle vehicle){
        if(spot != null && spot.isOccupied() && spot.getVehicle().equals(vehicle)){
            spot.vacate();
            System.out.println(vehicle.getVehicleType() + " vacated the spot: " + spot.getSpotNumber());
        }else {
            System.out.println("Invalid Operation: Either spot is already vacant or vehicle doesn't match");
        }
    }

    // Method to find a spot by its number
    public ParkingSpot getSpotByNumber(int SpotNumber){
        for(ParkingSpot spot: parkingSpots){
            if(spot.getSpotNumber() == SpotNumber){
                return spot;
            }
        }
        return null;
    }
}
