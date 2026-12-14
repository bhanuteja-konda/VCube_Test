package com.exception;

import java.util.Scanner;

class InvalidPasswordException extends Exception{}
public class PasswordExceptionDriver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Password : ");
		String pass = sc.next();
		try {
			sc.close();
			if(pass.length()<8) {
				throw new InvalidPasswordException();
			}
			System.out.println("Password Accepted ! ");
		}
		catch (InvalidPasswordException ipe) {
			ipe.printStackTrace();
		}
		sc.close();
	}

}
