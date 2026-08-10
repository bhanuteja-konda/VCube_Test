package com.operators.loops;
import java.util.*;
// Print numbers divisible by 3.
public class LoopsAss1 {
	static void numsDivbyThree(int n){
		for(int i=0;i<=n;i++) {
			if(i%3==0) {
				System.out.print(i+" ");
			}
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		numsDivbyThree(n);
		sc.close();
	}

}
