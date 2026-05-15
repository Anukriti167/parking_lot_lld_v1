package com.anukriti.parking_lot_lld;

import com.anukriti.parking_lot_lld.factory.Vehicle;
import com.anukriti.parking_lot_lld.factory.VehicleFactory;
import com.anukriti.parking_lot_lld.model.common_enums.DurationType;
import com.anukriti.parking_lot_lld.model.common_enums.ParkingSpotType;
import com.anukriti.parking_lot_lld.model.common_enums.VehicleType;
import com.anukriti.parking_lot_lld.model.parking_spot.BikeParkingSpot;
import com.anukriti.parking_lot_lld.model.parking_spot.CarParkingSpot;
import com.anukriti.parking_lot_lld.model.parking_spot.ParkingSpot;
import com.anukriti.parking_lot_lld.service.ParkingLotService;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.BasicHourlyRateStrategy;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.ParkingFeeStrategy;
import com.anukriti.parking_lot_lld.strategy.fare_strategy.PremiumRateStrategy;
import com.anukriti.parking_lot_lld.strategy.payment_strategy.CashPayment;
import com.anukriti.parking_lot_lld.strategy.payment_strategy.CreditCardPayment;
import com.anukriti.parking_lot_lld.strategy.payment_strategy.PaymentStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ParkingLotLldApplication {

	public static void main(String[] args) {
		List<ParkingSpot> parkingSpots = new ArrayList<>();
		parkingSpots.add(new CarParkingSpot(1, ParkingSpotType.CAR));
		parkingSpots.add(new CarParkingSpot(2,ParkingSpotType.CAR));
		parkingSpots.add(new BikeParkingSpot(3, ParkingSpotType.BIKE));
		parkingSpots.add(new BikeParkingSpot(4, ParkingSpotType.CAR));

		ParkingLotService parkingLot = new ParkingLotService(parkingSpots);

		ParkingFeeStrategy basicHourlyRateStrategy = new BasicHourlyRateStrategy();
		ParkingFeeStrategy premiumRateStrategy = new PremiumRateStrategy();

		Vehicle car1 = VehicleFactory.createVehicle(VehicleType.CAR, "CAR123", basicHourlyRateStrategy);
		Vehicle car2 = VehicleFactory.createVehicle(VehicleType.CAR, "CAR345", basicHourlyRateStrategy);

		Vehicle bike1 = VehicleFactory.createVehicle(VehicleType.BIKE, "BIKE456", premiumRateStrategy);
		Vehicle bike2 = VehicleFactory.createVehicle(VehicleType.BIKE, "BIKE123", premiumRateStrategy);

		ParkingSpot carSpot = parkingLot.parkVehicle(car1);
		ParkingSpot bikeSpot = parkingLot.parkVehicle(bike1);

		ParkingSpot carSpot2 = parkingLot.parkVehicle(car2);
		ParkingSpot bikeSpot2 = parkingLot.parkVehicle(bike2);

		Scanner scanner = new Scanner(System.in);
		System.out.println("Select payment method for your vehicle:");
		System.out.println("1. Credit Card");
		System.out.println("2. Cash");
		int paymentMethod = scanner.nextInt();

		// Process payments using Strategy Patterns
		if (carSpot != null) {
			double carFee = car1.calculateFee(2, DurationType.HOURS);
			PaymentStrategy carPaymentStrategy =
					getPaymentStrategy(paymentMethod, carFee);
			carPaymentStrategy.processPayment(carFee);
			parkingLot.vacateSpot(carSpot, car1);
		}
		if (bikeSpot != null) {
			// Calculate fee using the specific strategy for the vehicle
			double bikeFee = bike1.calculateFee(3, DurationType.HOURS);
			PaymentStrategy bikePaymentStrategy =
					getPaymentStrategy(paymentMethod, bikeFee);
			bikePaymentStrategy.processPayment(bikeFee);
			parkingLot.vacateSpot(bikeSpot, bike1);
		}
		scanner.close();
	}

	private static PaymentStrategy getPaymentStrategy(
			int paymentMethod, double fee) {
		switch (paymentMethod) {
			case 1:
				return new CreditCardPayment(fee);
			case 2:
				return new CashPayment(fee);
			default:
				System.out.println("Invalid choice! Default to Credit card payment.");
				return new CreditCardPayment(fee);
		}
	}
}
