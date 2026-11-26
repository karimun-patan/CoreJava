package Inheritance;

//Parent Class
class Vehicle1 {
 void fuelUp() {
     System.out.println("Filling up fuel tank.");
 }
}

//Child Class 1
class Car2 extends Vehicle1 {
 void openTrunk() {
     System.out.println("Car trunk opened.");
 }
}

//Child Class 2
class Bike extends Vehicle1 {
 void kickStart() {
     System.out.println("Bike kick-started.");
 }
}

public class HierarchicalInheritance {
 public static void main(String[] args) {
     Car2 car = new Car2();
     car.fuelUp();
     car.openTrunk();

     Bike bike = new Bike();
     bike.fuelUp();
     bike.kickStart();
 }
}


