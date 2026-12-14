package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TestArrays04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the Array Elements : ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(arr));
		sc.close();
	}

}
