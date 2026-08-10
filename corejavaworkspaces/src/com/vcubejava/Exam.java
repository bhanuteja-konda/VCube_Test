package com.vcubejava;
import java.util.*;
public class Exam {
	static int[] discountPrices(int n, int[] prices) {
		int[] newprices = new int[n];
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				if(prices[i]>prices[j]) {
					newprices[i]=prices[i]-prices[j];
					break;
				}else {
					j++;
				}
			}if(prices[n-2]<prices[n-1]) {
				newprices[n-2]= prices[n-2];
				newprices[n-1]=prices[n-1];
			}else {
				newprices[n-1]= prices[n-1];
			}
		}
		return newprices;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array : ");
		int n =sc.nextInt();
		int prices[] = new int[n];
		for(int i=0;i<prices.length;i++) {
			prices[i] = sc.nextInt();
		}
		int[] res = discountPrices(n,prices);
		String ans = Arrays.toString(res);
		System.out.println(ans);
		sc.close();
	}

}
