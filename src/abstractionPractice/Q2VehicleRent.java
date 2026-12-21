package abstractionPractice;


//### **Question 2: Vehicle Rental System (Method Overriding)**
//
//Create a Java program to calculate vehicle rental charges using method overriding.
//
//- Create a parent class `Vehicle` with attributes `vehicleNumber` and `rentPerDay`.
//- Define a method `calculateRent(int days)`.
//- Create three subclasses: `Car`, `Bike`, and `Bus`.
//- Override the `calculateRent()` method in each subclass.
//- Add an additional service charge:
//  - Car: Rs. 500
//  - Bike: Rs. 100
//  - Bus: Rs. 1,000
//- Calculate and display the total rental cost for each vehicle.



//Parent Class
class Vehicle{
	private String vehicleNumber;
	private double rentPerDay;
	
	public Vehicle(String vehicleNumber, double rentPerDay) {
		this.vehicleNumber = vehicleNumber;
		this.rentPerDay = rentPerDay;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public double calculateRent(int days) {
		return rentPerDay * days;
	}
	
	public void displayBill(String vehicleType, int days) {
		System.out.println(vehicleType + " [" + vehicleNumber + "] for "+ days + "days -> Total REnt: Rs. " + calculateRent(days));
	}
	
}
//Subclass 1: Car
class Car extends Vehicle{
	private static final double SERVICE_CHARGE = 500.0;
	
	public Car(String vehicleNumber, double rentPerDay) {
		super(vehicleNumber,rentPerDay);
	}
	
	@Override
	public double calculateRent(int days) {
		return super.calculateRent(days) + SERVICE_CHARGE;
	}
}
//Subclass 2: Bike
class Bike extends Vehicle{
	private static final double SERVICE_CHARGE = 100.0;
	
	public Bike(String vehicleNumber, double rentPerDay) {
		super(vehicleNumber,rentPerDay);
	}
	
	@Override
	public double calculateRent(int days) {
		return super.calculateRent(days) + SERVICE_CHARGE;
	}
}
//Subclass 3: Bus
class Bus extends Vehicle{
	private static final double SERVICE_CHARGE = 1000.0;
	
	public Bus(String vehicleNumber, double rentPerDay) {
		super(vehicleNumber,rentPerDay);
	}
	
	@Override
	public double calculateRent(int days) {
		return super.calculateRent(days) + SERVICE_CHARGE;
	}

}

public class Q2VehicleRent{
	public static void main(String[] args) {
		int rentDays = 3;
		Vehicle car = new Vehicle("BA 1 PA 1234",3000);
		Vehicle bike = new Vehicle("BA 2 PA 5678",800);
		Vehicle bus = new Vehicle("BA 3 PA 0001",8000);
		
		car.displayBill("Car", rentDays);
		bike.displayBill("Bike", rentDays);
		bus.displayBill("Bus", rentDays);
	}
}
