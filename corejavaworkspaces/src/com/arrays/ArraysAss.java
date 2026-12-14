package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysAss {
	double averageOfArrayElements(int[] arr) {
		double avg = 0;
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		avg = sum / arr.length;
		return avg;
	}

	int[] printArrayElements(int[] arr, int n) {
		int[] res = new int[n];
		for (int i = 0; i < n; i++) {
			res[i] = arr[i];
		}
		return res;
	}

	int sumOfArrayElememts(int[] arr) {
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		return sum;
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Elements : ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int res[] = printArrayElements(arr, n);
		System.out.println(Arrays.toString(res));
		int sum = sumOfArrayElememts(arr);
		System.out.println("The Sum of Elements in the Array : " + sum);
		double avg = averageOfArrayElements(arr);
		System.out.println("The Average of the Elements in the Array : " + avg);
		sc.close();

	}

}
