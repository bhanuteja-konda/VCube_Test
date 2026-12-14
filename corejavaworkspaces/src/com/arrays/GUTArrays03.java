package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class GUTArrays03 {
	static int[] selectionSort(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {
			int temp = 0;
			int minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
				if (minIndex != i) {

					if (arr[i] > arr[j]) {
						temp = arr[i];
						arr[i] = arr[j];
						arr[j] = temp;
					}
				}
			}

		}
		return arr;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Elements in the Array : ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int[] res = selectionSort(arr);
		System.out.println(Arrays.toString(res));
		sc.close();

	}

}
