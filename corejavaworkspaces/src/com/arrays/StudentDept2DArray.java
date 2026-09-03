package com.arrays;

import java.util.Scanner;

public class StudentDept2DArray {
	static String[][] printDetails(String[][] arr) {
		String[][] res = new String[arr.length][arr[0].length];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of rows : ");
		int n = sc.nextInt();
		System.out.println("Enter the number of columns : ");
		int m = sc.nextInt();
		String[][] arr = new String[n][m];
		arr[0][0] = "Employee number";
		arr[0][1] = "Employee name";
		arr[0][2] = "Department number";
		arr[0][3] = "department name";

		for (int i = 1; i < n; i++) {
			for (int j = 0; j < m; j++) {
				arr[i][j] = sc.next();
			}
		}
		printDetails(arr);
//		String[][] res = printDetails(arr);
//		System.out.print(res);
		sc.close();
	}

}
