package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class GUTArray06 {

	static int[] printIndex(int[] arr, int target) {
		int[] arr1 = { -1, -1 };
		int left = 0;
		int right = arr.length - 1;
		for (int i = 0; i < arr.length; i++) {
			if (arr[left] == target) {
				arr1[0] = left;
				break;
			} else {
				left++;
			}
		}
		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[right] == target) {
				arr1[1] = right;
				break;
			} else {
				right--;
			}
		}
		return arr1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the elements into the Array : ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the Target number : ");
		int target = sc.nextInt();
		int[] res = printIndex(arr, target);
		System.out.println(Arrays.toString(res));
		sc.close();
	}

}
