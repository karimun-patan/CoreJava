package Inheritance;

//Parent Class
class Vehicle {
 void start() {
     System.out.println("Vehicle engine started.");
 }
}

//Child Class
class Car extends Vehicle {
 void drive() {
     System.out.println("Car is driving on 4 wheels.");
 }
}

public class SingleInheritance {
 public static void main(String[] args) {
     Car myCar = new Car();
     myCar.start(); // Inherited from Vehicle
     myCar.drive(); // Defined in Car
 }
}


