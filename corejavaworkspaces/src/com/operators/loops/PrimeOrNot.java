package com.operators.loops;

import java.util.Scanner;

//1.write a java program to print given number is prime or not.
public class PrimeOrNot {
	static boolean isPrime(int n) {
		boolean status = true;
		for (int i = 2; i <= n / 2; i++) {
			if (n == 0 || n == 1) {
				return false;
			}
			if (n % i == 0) {
				status = false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		boolean res = isPrime(n);
		if (res) {
			System.out.println("It is a Prime number !!");
		} else {
			System.out.println("Not a Prime Number !!");
		}
		sc.close();
	}

}
