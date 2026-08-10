package com.operators.loops;

import java.util.Scanner;
//Sum of even numbers.
//Sum of odd numbers.

public class LoopsAss6 {
	static int sumOfEven(int n,int m) {
		int sum=0;
		for(int i=n;i<=m;i++) {
			if(i%2==0) {
				sum+=i;
			}
		}
		return sum;
	}
	static int sumOfOdd(int n,int m) {
		int sum=0;
		for(int i=n;i<=m;i++) {
			if(i%2!=0) {
				sum+=i;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range : ");
		int n = sc.nextInt();
		System.out.println("Upto :  ");
		int m = sc.nextInt();
		int res = sumOfEven(n,m);
		int ans = sumOfOdd(n,m);
		System.out.println("The sum of "+ n + " even numbers will be : "+res);
		System.out.println("The sum of "+ n + " odd numbers will be : "+ans);

		sc.close();
	}

}
