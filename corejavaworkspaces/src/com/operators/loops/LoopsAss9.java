package com.operators.loops;
// Sum of Cubes
import java.util.Scanner;
public class LoopsAss9 {
	int sumOfCubes(int n){
		int sum=0;
		
		for(int i=1;i<=n;i++) {
			sum+=(i*i*i);
		}
		return sum;
	}
	
	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range upto which number should be add : ");
		int n = sc.nextInt();
		int res = sumOfCubes(n);
		System.out.println("The result of sum of cubes will be : "+res);
		sc.close();
	}
}
