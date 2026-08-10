package com.operators.loops;

import java.util.Scanner;

public class PrintPrimeNumbers {
	static void printPrimes(int n) {
		int arr[]=new int[n];
		int x=0;
		for (int i = 2; i <= n; i++) {
			int count = 0;
			
			for (int j = 1; j <=i; j++) {
				if (i % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(i);
				arr[x]=i;
				x++;

			}
		}
		System.out.println(arr[2]);
//		for(int i=0;i<n;i++) {
//			if(arr[i]!=0) {
//				System.out.print(arr[i]+ " ");
//			}
//		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range : ");
		int n = sc.nextInt();
		printPrimes(n);
		sc.close();
	}

}
