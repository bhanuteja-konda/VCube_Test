package com.operators;
public class LSDemo1 {
	static void printAlphabets() {
//		for(char ch='Z';ch>='A';ch--) {
//			System.out.print(ch+" ");
//			System.out.println();
//		}
		for(char ch = 'A';ch<='Z';ch++) {
			char ch1=(char) ((char)'Z'-(ch-'A')) ;
			System.out.print(ch1+ " ");
		}
	}
	public static void main(String[] args) {
		printAlphabets();
		
	}

}
