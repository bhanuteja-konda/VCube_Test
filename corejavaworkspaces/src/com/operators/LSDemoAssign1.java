package com.operators;

import java.util.Scanner;
//Write a Java program to print the multiplication table of a given number from 1 to 10.

public class LSDemoAssign1 {
	static void printTable(int n) {
		for(int i=1;i<=10;i++) {
			System.out.println(n+" * "+i+" = " + (n*i));
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		System.out.println("The table for the given number will be : ");
		printTable(n);
		sc.close();
	}

}
