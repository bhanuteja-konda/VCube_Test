package com.operators.loops;
// Sum of Digits
import java.util.Scanner;

public class LoopsAss10 {
	static int sumOfDigits(int n) {
		int sum=0;
		while(n>0) {
			sum+=n%10;
			n=n/10;
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int res = sumOfDigits(n);
		System.out.println("The sum of Digits will be : " + res);
		sc.close();
	}

}
