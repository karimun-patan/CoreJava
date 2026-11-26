package Inheritance;

//Base Class
class Vehicle2 {
 void generalInfo() {
     System.out.println("This is a mode of transport.");
 }
}

//Interface 1
interface CarFeatures {
 void fourWheelStability();
}

//Interface 2
interface BikeFeatures {
 void handlebarSteering();
}

//Child Class combining Class Inheritance + Multiple Interfaces
class QuadBike extends Vehicle2 implements CarFeatures, BikeFeatures {
 public void fourWheelStability() {
     System.out.println("Has 4 wheels for balance like a Car.");
 }

 public void handlebarSteering() {
     System.out.println("Uses handlebars for steering like a Bike.");
 }

 void offroad() {
     System.out.println("QuadBike ready for all-terrain off-roading!");
 }
}

public class HybridInheritance {
 public static void main(String[] args) {
     QuadBike atv = new QuadBike();
     atv.generalInfo();         // From Vehicle class
     atv.fourWheelStability();  // From CarFeatures interface
     atv.handlebarSteering();   // From BikeFeatures interface
     atv.offroad();             // From QuadBike class
 }
}

