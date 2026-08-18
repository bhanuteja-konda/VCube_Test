package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class PosNegZeroArrays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		int posCount = 0;
		int negCount = 0;
		int zeroCount = 0;
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < n; i++) {
			if (arr[i] == 0) {
				zeroCount++;
			} else if (arr[i] > 0) {
				posCount++;
			} else {
				negCount++;
			}
		}
		int[] posArr = new int[posCount];
		int[] negArr = new int[negCount];
		int[] zeroArr = new int[zeroCount];
		int z = 0;
		int p = 0;
		int ne = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] == 0) {
				zeroArr[z] = arr[i];
				z++;
			} else if (arr[i] > 0) {
				posArr[p] = arr[i];
				p++;
			} else {
				negArr[ne] = arr[i];
				ne++;
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(zeroArr));
		System.out.println(Arrays.toString(posArr));
		System.out.println(Arrays.toString(negArr));

		sc.close();
	}

}
