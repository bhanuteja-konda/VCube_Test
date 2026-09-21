package com.exception;

import java.util.Scanner;

public class TestExc01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String 1 : ");
		String string1 = sc.next();
		System.out.println("Enter the String 2 : ");
		String string2 = sc.next();
		int int1 = Integer.parseInt(string1);
		int int2 = Integer.parseInt(string2);
		try {
			int res = int1 / int2;
			System.out.println(res);
		} catch (ArithmeticException e) {
			System.out.println("Arithematic Exception !!");
		}
//		int[] arr = new int[5];
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("Enter the Index of the Array : ");
		int index = sc.nextInt();
		try {
			System.out.println(arr[index]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Out Of Bounds Exception !!");
		}
		System.out.println("Enter the String value : ");
		String s3 = sc.next();
		try {
			int int3 = Integer.parseInt(s3);
		} catch (NumberFormatException e) {
			System.out.println("Number Format Exception !!");
		}

		sc.close();
	}

}
