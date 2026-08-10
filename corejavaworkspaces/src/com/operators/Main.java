package com.operators;

public class Main {

	public static void main(String[] args) {
		int a = 2;
		int b = 4;
		int c = 6;
		int d = 8;
		a=a++ + ++b+c++ + ++d + ++a + b++ + ++c;
		System.out.println("a="+a);
		System. out.println("b= " + b);
		System.out.println("c =" + c);
		System.out.println("d=" + d);
	}

}
