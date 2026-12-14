package com.exception;

import java.util.Scanner;

class DuplicateUsernameException extends Exception {
}

public class DuplicateUsernameExceptionDriver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] userNames = { "BhanuTeja", "Manideep", "Mahindra", "TalhaBhai", "Vishnu" };
		System.out.println("Enter the UserName : ");
		String user = sc.next();
		try {
			for (String users : userNames) {
				if (users.equalsIgnoreCase(user)) {
					throw new DuplicateUsernameException();
				}
			}
			System.out.println("Account Created !!");

		} catch (DuplicateUsernameException due) {
			System.out.println("It is an Exception !!");
		}finally {
			sc.close();
		}
	}

}
