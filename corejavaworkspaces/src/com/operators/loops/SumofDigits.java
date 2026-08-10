package com.operators.loops;

import java.util.Scanner;

public class SumofDigits {
	static int findSum(int n) {
		int res = 0;
		if(n>=0 && n<=9) {
			return n;
		}else {
			for(;n>0;) {
				int rem = n%10;
				res+=rem;
				n=n/10;
			}
		}
		
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n  = sc.nextInt();
		int ans = findSum(n);
		System.out.println(ans);
		sc.close();
	}

}
