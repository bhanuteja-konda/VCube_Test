package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class CountFreq {
	static void evenFreqPrintArray(int[] arr) {
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				count++;
			}
		}

		int[] newarr = new int[count];
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < newarr.length; j++) {
				if (arr[i] % 2 == 0) {
					newarr[j] = arr[i];
				}
			}
		}
		int[] dupnewarr = newarr;
		for (int i = 0; i < newarr.length; i++) {
			boolean found = false;
			for (int j = i; j < newarr.length; j++) {
				if (dupnewarr[j] == newarr[i]) {
					found = true;
					break;
				}
			}
			if (found) {
				continue;
			}
			for (int k = i + 1; k < newarr.length; k++) {
				if (dupnewarr[k] == newarr[i]) {
					found = true;
					break;
				}
			}
			if(found) {
				System.out.print(newarr[i]+ " ");
			}

		}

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
		evenFreqPrintArray(arr);
		sc.close();
	}

}
