package com.exception;

import java.lang.reflect.Array;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OnlineStudent {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			String name = null;
			System.out.println(name.length());
		} catch (NullPointerException ne) {
			System.out.println("NullPointerException");
		}
		try {
			System.out.println("Enter the age of the Person : ");
			int age = sc.nextInt();
			System.out.println(age);
		} catch (InputMismatchException ime) {
			System.out.println("InputMismatchException");
		}
		try {
			int avg = (10 + 20 + 30 + 40 + 50) / 0;
			System.out.println(avg);
		} catch (ArithmeticException ae) {
			System.out.println("ArithmeticException");
		}
		try {
			int[] arr = { 10, 20, 30, 40, 50, 60 };
			System.out.println(arr[6]);
		} catch (ArrayIndexOutOfBoundsException ae) {
			System.out.println("ArrayIndexOutOfBoundsException");
		} finally {
			System.out.println("Finally method called !! ");
		}
		sc.close();
	}

}
