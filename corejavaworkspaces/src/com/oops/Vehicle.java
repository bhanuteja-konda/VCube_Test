package com.oops;

public class Vehicle {
	void start() {
		System.out.println("Start method called in the Vehicle !!");
	}
}

class Car extends Vehicle {

	@Override
	void start() {
		System.out.println("Start method inside the Car class is called !!");
	}

	void drive() {
		System.out.println("Drive method called !!");
	}

	void main() {
		Vehicle v = new Vehicle();
		v.start();
		Car c = new Car();
		c.start();
		c.drive();
	}
}
