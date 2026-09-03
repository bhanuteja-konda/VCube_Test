package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class RoundFigMarks {
	static void newRoundedArray(int[] arr) {
		int res = 0;
		for (int i = 0; i < arr.length; i++) {
			res = arr[i] / 10;
			int rem = arr[i] % 10;
			if (rem >= 0 && rem <= 5) {
				arr[i] = res * 10;
			} else if (rem > 5 && rem <= 9) {
				arr[i] = (res + 1) * 10;
			}
		}
		System.out.println(Arrays.toString(arr));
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
		newRoundedArray(arr);
		sc.close();
	}

}
