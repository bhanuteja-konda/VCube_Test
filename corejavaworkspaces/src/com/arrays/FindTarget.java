package com.arrays;

import java.util.Scanner;

public class FindTarget {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Target Value : ");
		int n = sc.nextInt();
		System.out.println("Enter the Size of the Array : ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < size; i++) {
			if (arr[i] == n) {
				System.out.print(i);
			}
		}
		sc.close();
	}

}
