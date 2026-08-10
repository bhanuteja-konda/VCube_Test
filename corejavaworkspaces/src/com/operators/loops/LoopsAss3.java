package com.operators.loops;
//Print alternate numbers.

import java.util.Scanner;

public class LoopsAss3 {

	void alternateNumbers(int n1, int n2) {
		System.out.println("The alternate numbers will be : ");
		for (int i = n1; i <= n2; i = i + 2) {
			System.out.print(i + " ");
		}
		System.out.println();
		for (int i = n1 + 1; i <= n2; i = i + 2) {
			System.out.print(i + " ");
		}
	}

	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range from : ");
		int n1 = sc.nextInt();
		System.out.println("Upto : ");
		int n2 = sc.nextInt();
		alternateNumbers(n1, n2);
		sc.close();
	}
}
