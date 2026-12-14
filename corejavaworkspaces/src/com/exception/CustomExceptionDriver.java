package com.exception;

import java.util.Scanner;

class InvalidAgeException extends Exception {
}

public class CustomExceptionDriver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Age : ");
		int age = sc.nextInt();
		sc.close();
		try {
			if (age < 18) {
				throw new InvalidAgeException();

			}
			System.out.println("Registration Successful !");

		} catch (InvalidAgeException ie) {
			ie.printStackTrace();
		}
	}

}
