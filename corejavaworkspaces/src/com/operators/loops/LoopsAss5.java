package com.operators.loops;

import java.util.Scanner;

//Sum of first N numbers.
public class LoopsAss5 {
	static int sum(int n) {
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum+=i;
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range : ");
		int n = sc.nextInt();
		int res = sum(n);
		System.out.println("The sum of "+ n + " numbers will be  : "+res);
		sc.close();
	}

}
