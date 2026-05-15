package com.anukriti.parking_lot_lld.controller;

import com.anukriti.parking_lot_lld.factory.Vehicle;
import com.anukriti.parking_lot_lld.model.parking_spot.ParkingSpot;
import com.anukriti.parking_lot_lld.service.ParkingLotService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
@AllArgsConstructor
public class ParkingLotController {
    private final ParkingLotService parkingLotService;

    //Method to find available spot based on vehicle type
    @PostMapping("/find")
    public ParkingSpot findAvailableSpot(@RequestBody Vehicle vehicle){
        return parkingLotService.findAvailableSpot(vehicle);
    }

    //Method to park vehicle
    @PostMapping("/park")
    public ParkingSpot parkVehicle(@PathVariable Vehicle vehicle){
        return parkingLotService.parkVehicle(vehicle);
    }

    // Method to vacate a parking spot
    @PutMapping("/vacate/{spotNumber}")
    public void vacateSpot(@PathVariable ParkingSpot spot, @RequestBody Vehicle vehicle){
        parkingLotService.vacateSpot(spot, vehicle);
    }

    // Method to find a spot by its number
    @GetMapping("/{spotNumber}")
    public ParkingSpot getSpotByNumber(@PathVariable int SpotNumber){
        return parkingLotService.getSpotByNumber(SpotNumber);
    }
}
