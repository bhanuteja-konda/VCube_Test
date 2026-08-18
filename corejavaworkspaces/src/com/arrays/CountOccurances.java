package com.arrays;

import java.util.Scanner;

public class CountOccurances {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to find occurances : ");
		int target = sc.nextInt();
		System.out.println("Enter the Size of the Array : ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		int count = 0;
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < size; i++) {
			if (arr[i] == target) {
				count++;
			}
		}
		System.out.println("The Occurances of " + target + " is : " + count);
		sc.close();

	}

}
