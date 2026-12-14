package com.arrays;

import java.util.Scanner;

public class GUTArrays07 {
	static int findsqrt(int n) {
		int[] arr = new int[(n / 2) + 1];
		int res = 0;
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int mid = (left + right) / 2;
			if (mid * mid == n) {
				res = mid;
				break;
			} else if (mid * mid > n) {
				right = mid - 1;
			} else {
				left = mid + 1;
			}
			if(res==0) {
				if((mid-1)*(mid-1)<n && (mid+1)*(mid+1)>n) {
					res=mid-1;
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int sqr = (int) Math.sqrt(n);
//		System.out.println(sqr);
		int res = findsqrt(n);
		System.out.println(res);
		sc.close();
	}

}
