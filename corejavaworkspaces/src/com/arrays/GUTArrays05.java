package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class GUTArrays05 {
	static int[] reverseArray(int[] arr) {
		int left = 0;
		int right = arr.length - 1;
		for (int i = 0; i < arr.length / 2; i++) {// { 10 , 20 ,30 , 40 , 50 }

			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;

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
		int[] res = reverseArray(arr);
		System.out.println(Arrays.toString(res));
		sc.close();

	}

}
