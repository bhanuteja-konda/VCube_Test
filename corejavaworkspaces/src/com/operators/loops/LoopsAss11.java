package com.operators.loops;

// Product of Digits
import java.util.Scanner;

public class LoopsAss11 {
	static int productOfDigits(int n) {
		int product = 1;
		while (n > 0) {
			product *= n % 10;
			n = n / 10;
		}
		return product;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		int ans = productOfDigits(num);
		System.out.println("The product of digits will be : " + ans);
		sc.close();
	}

}
