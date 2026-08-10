package com.operators.loops;
import java.util.*;
public class LoopsAss2 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		for(int i=2;i<=n;i=i+4) {
			System.out.println(i);
		}
		sc.close();
	}

}
