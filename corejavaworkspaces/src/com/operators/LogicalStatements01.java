package com.operators;
import java.util.Scanner;
public class LogicalStatements01 {
void main() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter 1 for Silver and its cost 200 !");
	System.out.println("Enter 2 for Gold and its cost 300 !");
	System.out.println("Enter 3 for Platinum and its cost 500 !");
	String yn= "";
	do {
	System.out.println("Enter your choice : ");
	int tictype=sc.nextInt();
	System.out.println("Enter the age : ");
	int age= sc.nextInt();
	

	switch(tictype) {
	case 1 -> {
		double sPrice = 200;
		if(age>=60) {
			sPrice = 0.9*sPrice;
			System.out.println("The New Silver Ticket Price will be "+sPrice);
		}else {
			System.out.println("The Silver Ticket Price will be "+sPrice);
		}
	}
	case 2 -> {
		double sPrice = 300;
		if(age>=60) {
			sPrice = 0.9*sPrice;
			System.out.println("The New Gold Ticket Price will be "+sPrice);
		}else {
			System.out.println("The Gold Ticket Price will be "+sPrice);
		}
	}
	case 3 -> {
		double sPrice = 500;
		if(age>=60) {
			sPrice = 0.9*sPrice;
			System.out.println("The New Platinum Ticket Price will be "+sPrice);
		}else {
			System.out.println("The Platinum Ticket Price will be "+sPrice);
		}
	}
	default -> {System.out.println("Invalid Ticket Type");
	}

	}
	System.out.println("Do you want to continue :");
	yn=sc.next();
	}while(yn.equalsIgnoreCase("yes"));
	sc.close();
}
}
