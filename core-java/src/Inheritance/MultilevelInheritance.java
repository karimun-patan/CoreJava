package Inheritance;

//Grandparent Class
class Vehic {
 void start() {
     System.out.println("Vehicle started.");
 }
}

//Parent Class
class Car1 extends Vehic {
 void drive() {
     System.out.println("Car is driving.");
 }
}

//Child Class
class ElectricCar extends Car1 {
 void charge() {
     System.out.println("Electric car is charging battery.");
 }
}

public class MultilevelInheritance {
 public static void main(String[] args) {
     ElectricCar tesla = new ElectricCar();
     tesla.start();  // From Vehicle
     tesla.drive();  // From Car
     tesla.charge(); // From ElectricCar
 }
}