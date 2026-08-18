package com.operators.loops;

import java.util.Scanner;

// Find the Largest Digit in a number
public class SmallDigit {
	int findSmallest(int n) {
		int min = n;
		for (; n > 0;) {
			int n1 = n % 10;
			if (n1 < min) {
				min = n1;
			}
			n = n / 10;
		}
		return min;
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int ans = findSmallest(n);
		System.out.println("The Smallest Digit in the number will be : " + ans);
		sc.close();
	}

}
