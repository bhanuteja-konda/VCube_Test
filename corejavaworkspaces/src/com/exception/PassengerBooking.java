package com.exception;

import java.util.Scanner;

 

public class PassengerBooking {
	static PassengerData[] passengerData = new PassengerData[5];

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Passenger name : ");
		String name = sc.next();
		System.out.println("Enter the Age : ");
		String age = sc.next();
		System.out.println("Enter the Seat number : ");
		String seatNo = sc.next();
		try {
			int name1 = Integer.parseInt(name);
			int age1 = Integer.parseInt(age);
			int seatNo1 = Integer.parseInt(seatNo);
			System.out.println(name1);
			System.out.println(age1);
			System.out.println(seatNo1);
		} catch (NumberFormatException ne) {
			System.out.println("NumberFormatException");
		}
		System.out.println("Enter the total amount : ");
		int amount = sc.nextInt();
		System.out.println("Enter the Number of Seats : ");
		int numofSeats = sc.nextInt();
		try {
			int result = amount / numofSeats;
			System.out.println(result);
		} catch (ArithmeticException ae) {
			System.out.println("ArithmeticException");
		}
		System.out.println("Enter the number of Passengers : ");
		int size = sc.nextInt();
		String[] passengerName = new String[size];
		for (int i = 0; i < size; i++) {
			passengerName[i] = sc.next();
		}
		try {
			System.out.println("Enter which Passenger Name you want : ");
			int reqsize = sc.nextInt();
			System.out.println(passengerName[reqsize]);
		} catch (ArrayIndexOutOfBoundsException se) {
			System.out.println("ArrayIndexOutOfBoundsException");
		}
		System.out.println("Enter the Details : ");
		for (int i = 0; i < 5; i++) {
			passengerData[i] = new PassengerData(sc.next(), sc.nextInt());
		}

		try {
			System.out.println();
		} catch (ClassCastException ce) {
			System.out.println("ClassCastException");
		}
		sc.close();

	}

}
