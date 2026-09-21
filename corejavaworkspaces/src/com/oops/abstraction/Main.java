package com.oops.abstraction;

// Developer, Tester, and Manager.

class Developer implements Attendance {

	@Override
	public void markAttendance() {
		System.out.println("Developer attendance marked !!");
	}
}

class Tester implements Attendance {
	@Override
	public void markAttendance() {
		System.out.println("Tester attendance marked !!");
	}
}

class Manager implements Attendance {
	@Override
	public void markAttendance() {
		System.out.println("Manager attendance marked !!");
	}
}

public class Main {

	public static void main(String[] args) {
		Attendance a;
		a=new Developer();
		a.markAttendance();
		a= new Tester();
		a.markAttendance();
		a= new Manager();
		a.markAttendance();
		
	}

}
