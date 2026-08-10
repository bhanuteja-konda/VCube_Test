package com.operators;

import java.util.Scanner;

public class TernaryOpAssign {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter the employee performance rating : ");
		double bonus= sc.nextDouble();
		if(bonus>0 && bonus<=5) {
		String eligibilty = (bonus>4)? "Eligible" : "Not Eligible";
		System.out.println(eligibilty);
		sc.close();
		}
	}

}
