package com.operators.loops;

// Count digits in a number
import java.util.Scanner;

public class CountDigits {
	static int countDigits(int n) {
		int count = 0;
		while (n > 0) {
			int rem = n % 10;
			if (n >= 0 || n <= 9) {
				count++;
			}
			n = n / 10;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int ans = countDigits(n);
		System.out.println("The count of the digits will be : " + ans);
		sc.close();
	}

}
