package com.arrays;

import java.util.Scanner;

public class TestArrays01 {
	void main() {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int arr[] = new int[n];

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int min = arr[0];
		int sec = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				sec = min;
				min = arr[i];

			} else if (arr[i] < sec && arr[i] != min) {
				sec = arr[i];
			}
		}
		System.out.println(min);
		System.out.println(sec);
		sc.close();
	}
}
