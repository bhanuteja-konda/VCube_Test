package com.oops.abstraction;
abstract class Payment{
	double amount;
	double transactionFee;
	abstract void pay(double amount);
}
class CreditCard extends Payment{

	@Override
	void pay(double amount) {
		transactionFee= 0.02*amount;
		System.out.println("Transaction fee : "+transactionFee);
		double totalAmount=amount+transactionFee;
		System.out.println("Total amount to be paid : "+totalAmount);
		System.out.println("Payment Successful");	}
	
}
class UPI extends Payment{

	@Override
	void pay(double amount) {
		transactionFee= 0;
		System.out.println("Transaction fee : "+transactionFee);
		double totalAmount=amount+transactionFee;
		System.out.println("Total amount to be paid : "+totalAmount);
		System.out.println("Payment Successful");	}
	
}
class NetBanking extends Payment{

	@Override
	void pay(double amount) {
		transactionFee= 10;
		System.out.println("Transaction fee : "+transactionFee);
		double totalAmount=amount+transactionFee;
		System.out.println("Total amount to be paid : "+totalAmount);
		System.out.println("Payment Successful");	}
	
}
public class DriverClass {

	public static void main(String[] args) {
		Payment p;
		p= new CreditCard();
		p.pay(10000);
		p= new UPI();
		p.pay(5000);	
		p= new NetBanking();
		p.pay(550);
	}

}
