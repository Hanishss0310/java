package p1;
class Vehicle {
String vehicleType;
int wheels;
public Vehicle() {
this.vehicleType = "Generic Vehicle";
this.wheels = 0;
}
public void displayVehicleInfo() {
System.out.println("Vehicle Type: " + vehicleType);
System.out.println("Number of wheels: " + wheels);
}
}

class Car extends Vehicle {
String brand;
String fuelType;
public Car() {
this.vehicleType = "Car";
this.wheels = 4;
this.brand = "Generic Brand";
this.fuelType = "Petrol";
}
public void displayCarInfo() {
displayVehicleInfo();
System.out.println("Brand: " + brand);
System.out.println("Fuel Type: " + fuelType);
}
}

class CarModel extends Car {
String modelName;
int year;
public CarModel() {
this.brand = "Tesla";
this.fuelType = "Electric";
this.modelName = "Model 3";
this.year = 2025;
}
public void displayModelInfo() {
displayCarInfo();
System.out.println("Model Name: " + modelName);
System.out.println("Manufacturing Year: " + year);
}
}

public class CarManufacturingScenario {
public static void main(String[] args) {
CarModel myCar = new CarModel();
myCar.displayModelInfo();
}
}