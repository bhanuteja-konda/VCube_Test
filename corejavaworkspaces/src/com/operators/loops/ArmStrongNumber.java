package com.operators.loops;

// Check Armstrong number.
import java.util.Scanner;

public class ArmStrongNumber {
	static boolean checkArmStrong(int n) {
		boolean status=false;
		int r=0;
		int target=n;
		int n1=n;
		int count=0;
		int sum=0;
		while(n>0) {
			n=n/10;
			count++;
		}
		while(n1>0) {//123
			r=n1%10;
			sum +=Math.powExact(r, count);
			n1=n1/10;
		}
		if(sum==target) {
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		boolean res = checkArmStrong(n);
		if (res) {
			System.out.println("It is an Armstrong Number !!");
		} else {
			System.out.println("Not an Armstrong Number!");
		}
		sc.close();
	}

}
