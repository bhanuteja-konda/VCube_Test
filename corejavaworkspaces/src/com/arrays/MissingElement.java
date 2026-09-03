package com.arrays;

import java.util.Scanner;

public class MissingElement {
	static void missingElement(int[] arr) {
//		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i - 1] < arr[i]) {
				if (arr[i] - arr[i - 1] != 1) {
					System.out.println(arr[i] + 1);
					;
				}
			}
		}
//		int size = arr.length + count;
//		System.out.println(count);
//		System.out.println(size);
//		int[] newarr = new int[size];
//		for (int i = 1; i < size; i++) {
//			if (arr[i - 1] < arr[i]) {
//				if (arr[i - 1] - arr[i] == 1) {
//					newarr[i-1]=arr[i];
//					newarr[i]=arr[i];
//				}else if (arr[i] - arr[i - 1] != 1) {
//					
//				}
//			}
//		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		System.out.println("Enter the Elements into the Array : ");
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		missingElement(arr);
		sc.close();
	}

}
