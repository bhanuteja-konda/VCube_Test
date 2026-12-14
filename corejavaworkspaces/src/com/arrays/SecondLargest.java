package com.arrays;

import java.util.Scanner;

public class SecondLargest {

	static int secondLargest(int[] arr) {
		int sec = Integer.MIN_VALUE;
		int lar = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > lar) {
				sec = lar;
				lar = arr[i];
			} else if (arr[i] > sec && arr[i] < lar) {
				sec = arr[i];
			}
		}
		return sec;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Elements : ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int sec = secondLargest(arr);
		System.out.println("The Second Largest Element will be : " + sec);
		sc.close();
	}

}
