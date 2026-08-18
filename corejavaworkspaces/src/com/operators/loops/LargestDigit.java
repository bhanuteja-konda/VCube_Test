package com.operators.loops;

import java.util.Scanner;

// Find the Largest Digit in a number
public class LargestDigit {
	int findLargest(int n) {
		int max = 0;
		for (; n > 0;) {
			int n1 = n % 10;
			if (n1 > max) {
				max = n1;
			}
			n = n / 10;
		}
		return max;
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int ans = findLargest(n);
		System.out.println("The Largest Digit in the number will be : " + ans);
		sc.close();
	}

}
