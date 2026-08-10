package com.operators;
import java.util.Scanner;
public class LSDemoVegetables {
	void main() {
		Scanner sc = new Scanner(System.in);
		String yn="";
		String vegyn = "";
		String fruyn="";
		int vegmoney=0;
		int frumoney=0;
		int totalMoney=0;
		do {
		System.out.println("Welcome to the Market ! ");
		System.out.println("Enter 1 for purchasing vegetables");
		System.out.println("Enter 2 for purchasing fruits : ");
		int vf=  sc.nextInt();

		switch(vf) {
		case 1 ->{
			do {
			System.out.println("Welcome to vegetable market ! ");
			System.out.println("Cost of Potatoes : 100");
			System.out.println("Cost of Tomatoes : 200");
			System.out.println("Cost of Onions : 300");
			System.out.println("Cost of ladiesfinger : 400");
			System.out.println("Cost of Cauliflower : 500");
			System.out.println("Enter P for purchasing Potatoes");
			System.out.println("Enter T for purchasing Tomatoes");
			System.out.println("Enter O for purchasing Onions");
			System.out.println("Enter L for purchasing Ladiesfinger");
			System.out.println("Enter C for purchasing Cauliflower");
			String veg= sc.next();
			switch(veg) {
			case "P" ->{
				System.out.println("Purchase successful");
				vegmoney+=100;
			}
			case "T" ->{
				System.out.println("Purchase successful");
				vegmoney+=200;
			}
			case "O" ->{
				System.out.println("Purchase successful");
				vegmoney+=300;
			}
			case "L" ->{
				System.out.println("Purchase successful");
				vegmoney+=400;
			}case "C" ->{
				System.out.println("Purchase successful");
				vegmoney+=500;
			}
			
			default->System.out.println("No vegetable is added !");
			}
			System.out.println("Do you want to continue in vegetables ? ");
			System.out.println("Enter yes or no");
			vegyn =sc.next();
			}while(vegyn.equalsIgnoreCase("yes"));

		}
		
		case 2 ->{
			do{
			System.out.println("Welcome to the fruit market ! ");
			System.out.println("Cost of Apple : 100");
			System.out.println("Cost of Banana : 200");
			System.out.println("Cost of Poemgranate : 300");
			System.out.println("Cost of Guava : 400");
			System.out.println("Cost of Orange : 500");
			System.out.println("Enter A for purchasing Apple ");
			System.out.println("Enter B for purchasing Banana ");
			System.out.println("Enter P for purchasing Pomegranate ");
			System.out.println("Enter G for purchasing Guava ");
			System.out.println("Enter O for purchasing Orange ");
			String fru= sc.next();
			switch(fru) {
			case "A" ->{
				System.out.println("Purchase successful");
				frumoney+=100;
			}
			case "B" ->{
				System.out.println("Purchase successful");
				frumoney+=200;
			}
			case "P" ->{
				System.out.println("Purchase successful");
				frumoney+=300;
			}
			case "G" ->{
				System.out.println("Purchase successful");
				frumoney+=400;
			}case "O" ->{
				System.out.println("Purchase successful");
				frumoney+=500;
			}
			default->System.out.println("No fruit is added !");
			}
			System.out.println("Do you want to continue in fruits ? ");
			System.out.println("Enter yes or no");
			fruyn =sc.next();
			}while(fruyn.equalsIgnoreCase("yes"));

		}	
		default -> System.out.println("Enter a valid number !!");
		}
		System.out.println("Do you want to Continue in Market ? ");
		System.out.println("Enter yes or no");
		yn=sc.next();
		}while(yn.equalsIgnoreCase("yes"));
		System.out.println("The vegetables cart price is "+vegmoney);
		System.out.println("The fruits cart price is "+frumoney);
		totalMoney= vegmoney+frumoney;
		System.out.println("The total cart price will be "+totalMoney);
		System.out.println("Successful exit");
		sc.close();
	}
}
