package com.operators.loops;
import java.util.Scanner;
public class NeonNumber {
	static void findNeon(int n) {
		int temp=n*n;
		int sum=0;
		for(;temp>0;) {
			int rem = temp%10;
			sum= sum+rem;
			temp = temp/10;
		}
		if(sum==n) {
			System.out.println("It is a neon number !");
		}else {
			System.out.println("It is not a neon number !");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		findNeon(n);
		sc.close();
		
		
	}

}
