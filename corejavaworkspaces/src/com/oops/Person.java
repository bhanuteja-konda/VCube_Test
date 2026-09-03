package com.oops;

public class Person {
	void name() {
		System.out.println("Name is K.BHANU TEJA !!");
	}
	void age() {
		System.out.println("Age is 21 !!");
	}
}
class Student1 extends Person{
	
	void collegeName() {
		System.out.println("College name is VIT AP UNIVERSITY !!");
	}
	void main() {
		Student1 s = new Student1();
		s.age();
		s.name();
		s.collegeName();
	}
}
