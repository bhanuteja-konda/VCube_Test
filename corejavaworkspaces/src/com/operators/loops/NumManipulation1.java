package com.operators.loops;
// Reverse a number
import java.util.Scanner;

public class NumManipulation1 {
	static int revNum(int n) {
		int rev = 0;
		int sum=0;
		while (n > 0) {
			rev = n % 10;
			n = n / 10;
			sum = (sum * 10) + rev;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int res = revNum(n);
		System.out.println("The reverse number will be : " + res);
		sc.close();
	}

}
