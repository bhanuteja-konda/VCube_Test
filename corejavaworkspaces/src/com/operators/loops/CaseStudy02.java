package com.operators.loops;

import java.util.Scanner;

// Arrays Case Study
public class CaseStudy02 {
	static void findMaxMarks(int[] arr) {
		int max = arr[0];
		int maxCount = 0;
		int minCount = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] >= 0 || arr[i] <= 100) {
				if (arr[i] > max) {
					max = arr[i];
				}
				if (arr[i] >= 40) {
					maxCount++;
				} else {
					minCount++;
				}
			} else {
				break;
			}
		}
		System.out.println("The number of Students scored 40 or above 40 are : " + maxCount);
		System.out.println("The number of Students scored below 40  are : " + minCount);
		System.out.println("The maximum marks will be : " + max);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[10];
		System.out.println("Enter the marks of the Students  : ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		findMaxMarks(arr);
		sc.close();
	}

}
