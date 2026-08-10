package com.operators.loops;

import java.util.Scanner;

// 1. Count even numbers from 1 to 100
public class LoopsAss4 {
	static int countEvens(int n ) {
		int count =0;
		for(int i =1;i<=n;i++) {
			if(i%2==0) {
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number range : ");
		int n =sc.nextInt();
		int res = countEvens(n);
		System.out.println("The Count of evens will be : "+res);
		
		sc.close();
	}

}
