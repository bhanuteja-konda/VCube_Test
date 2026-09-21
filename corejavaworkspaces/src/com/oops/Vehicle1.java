package com.oops;

public class Vehicle1 {
	int speed = 50;

	void display() {
		System.out.println("Vehicle1 ");
	}
}

class Car1 extends Vehicle1 {
	int speed = 100;
	
	@Override
	void display() {
		System.out.println("Car1");
	}

	void main() {
		Vehicle1 c = new Car1();
		System.out.println(speed);
		c.display();
	}
}
