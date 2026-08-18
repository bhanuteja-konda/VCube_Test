package com.arrays;

import java.util.Random;
import java.util.Scanner;

public class RandomNumber {
	static void findGame(int n) {
		Scanner sc = new Scanner(System.in);
		int count = 0;
		int chances = 3;
		while (count < 3) {
			System.out.println("Enter the Number : ");
			if (n == sc.nextInt()) {
				System.out.println("You won the Game !!");
				break;
			} else if (chances > 1) {
				chances--;
				System.out.println("Try again !! You have only " + chances + " left !!");
				count++;
			} else {
				System.out.println("You lost the Game !!");
				break;
			}
		}

		sc.close();
	}

	public static void main(String[] args) {
//		int n = (int) (Math.random() * 11);
		Random r = new Random();
		int n = r.nextInt(1, 11);
		System.out.println(n);
		findGame(n);
	}

}
