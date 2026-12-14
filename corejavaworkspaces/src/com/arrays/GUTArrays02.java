package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class GUTArrays02 {
	static int[] bubbleSort(int[] arr) {

		int temp = 0;
		for (int i = 0; i < arr.length-1; i++) {
			boolean swap = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swap = true;
				}

			}
			if (!swap) {
				break;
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
		int[] res = bubbleSort(arr);
		System.out.println(Arrays.toString(res));
		sc.close();
	}

}
