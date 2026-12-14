package com.arrays;

import java.util.Scanner;

public class TestArrays02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int max = Integer.MIN_VALUE;
		int sec = Integer.MIN_VALUE;
		;
		int th = Integer.MIN_VALUE;
		;
		for (int i = 0; i < n; i++) {
			if (arr[i] == max || arr[i] == sec || arr[i] == th) {
				continue;
			} else if (arr[i] > max) {
				th = sec;
				sec = max;
				max = arr[i];
			} else if (arr[i] > sec && arr[i] < max) {
				th = sec;
				sec = arr[i];
			} else if (arr[i] < sec && arr[i] > th && arr[i] < max) {
				th = arr[i];
			}
		}
		System.out.println(max);
		System.out.println(sec);
		System.out.println(th);
		sc.close();
	}

}
