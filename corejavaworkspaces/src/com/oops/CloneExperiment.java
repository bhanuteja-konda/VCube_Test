package com.oops;

class Student implements Cloneable {
	int sID;
	String sName;
	Address add;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Student(int sID, String sName, Address add) {
		this.sID = sID;
		this.sName = sName;
		this.add = add;
	}
}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}

}

public class CloneExperiment {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address a = new Address("Nandyal");
		Student s1 = new Student(153, "Bhanu Teja", a);
		Student s2 = (Student) s1.clone();

		System.out.println(s1.sID);
		System.out.println(s1.sName);
		System.out.println(s1.add.city);
		System.out.println("Afetr Cloning ------------- !!");
		System.out.println(s2.sID);
		System.out.println(s2.sName);
		System.out.println(s2.add.city);
		System.out.println("------------------------------------");
		s2.sID = 102;
		s2.add.city = "Kerala";
		s2.sName = "Konda";
		System.out.println(s1.sID);
		System.out.println(s1.sName);
		System.out.println(s1.add.city);
		System.out.println("Afetr Cloning ------------- !!");
		System.out.println(s2.sID);
		System.out.println(s2.sName);
		System.out.println(s2.add.city);
		

	}

}
