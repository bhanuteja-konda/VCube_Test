package com.operators.loops;

//// Sum of Factorials
import java.util.Scanner;

public class LoopsAss12 {
	static int sumOfFact(int n) {
		int sum = 0;

		for (int j = n; j >= 1; j--) {
			int fact = 1;
			for (int i = j; i >= 1; i--) {
				fact *= i;
			}
			sum = sum + fact;
		}

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range  : ");
		int num = sc.nextInt();
		int ans = sumOfFact(num);
		System.out.println("The sum of factorial values will be : " + ans);
		sc.close();
	}

}
