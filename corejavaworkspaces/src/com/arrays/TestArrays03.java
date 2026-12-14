package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TestArrays03 {
	static int[] reverseArray(int[] arr) {
		int left = 0;
		int right = arr.length - 1;
		int temp = 0;
		int count = 0;
		if (arr.length % 2 != 0) {
			while (left != right) {
				temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
			}
		} else {
			while (count != arr.length / 2) {
				temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				count++;
				left++;
				right--;
			}
		}

		return arr;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the Array Elements : ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		sc.close();
		int[] res = reverseArray(arr);
		System.out.println(Arrays.toString(res));
	}

}
