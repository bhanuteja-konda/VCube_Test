package com.careermatch.main;

import java.util.Scanner;

import com.careermatch.Intrests;
import com.careermatch.Skills;
import com.careermatch.User;

public class CareerMatchApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Name : ");
		String userName = sc.nextLine();
		
		System.out.println("Enter Your Age : ");
		int age = sc.nextInt();

		// Skills
		System.out.println("Enter Number of Skills : ");
		int sizeOfSkills = sc.nextInt();
		Skills[] skills = new Skills[sizeOfSkills];
		for (int i = 0; i < sizeOfSkills; i++) {
			System.out.println("Enter the skill " + (i + 1) + " : ");
			String skillName = sc.next();
			System.out.println("Enter the rating from 0 to 100 :  ");
			int rating = sc.nextInt();
			skills[i] = new Skills(skillName, rating);
		}

		// Interests
		System.out.println("Enter the number of Intrests : ");
		int sizeOfIntrests = sc.nextInt();
		sc.nextLine();
		Intrests[] intrests = new Intrests[sizeOfIntrests];
		for (int i = 0; i < sizeOfIntrests; i++) {
			System.out.print("Intrest " + (i + 1) + " : ");
			String intrest = sc.nextLine();
			intrests[i] = new Intrests(intrest);
		}
		User user = new User(userName, age, skills, intrests);
		user.displayProfile();

		sc.close();
	}

}
