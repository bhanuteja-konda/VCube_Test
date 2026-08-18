package com.operators.loops;

import java.util.Scanner;

public class SecondLargest {
	static int findSecondLargestDigit(int n) {
		int res=0;
		int rem=0;
		while(n>0) {
			rem=n%10;
			if(rem>res) {
				res=rem;
			}
			n=n/10;
		}
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n  =sc.nextInt();
		int res = findSecondLargestDigit(n);
		System.out.println(res);
		sc.close();
	}

}
