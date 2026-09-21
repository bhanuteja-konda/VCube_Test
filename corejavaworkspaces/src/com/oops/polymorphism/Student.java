package com.oops.polymorphism;

import java.util.Scanner;

public class Student {
	void calculateGrade(double marks) {

	};
}

class EngineeringStudent extends Student {

	@Override
	void calculateGrade(double marks) {
		String grade = "";
		if (marks >= 90.0) {
			grade = "A+";
		} else if (marks >= 80.0) {
			grade = "A";
		} else if (marks >= 70.0) {
			grade = "B";
		} else if (marks >= 60.0) {
			grade = "C";
		} else if (marks >= 50.0) {
			grade = "D";
		} else {
			grade = "F";
		}
		System.out.println("The Grade of the Engineering Student is " + grade);

	};

}

class MedicalStudent extends Student {

	@Override
	void calculateGrade(double marks) {
		String grade = "";
		if (marks >= 90.0) {
			grade = "A+";
		} else if (marks >= 80.0) {
			grade = "A";
		} else if (marks >= 70.0) {
			grade = "B";
		} else if (marks >= 60.0) {
			grade = "C";
		} else if (marks >= 50.0) {
			grade = "D";
		} else {
			grade = "F";
		}
		System.out.println("The Grade of the Medical Student is " + grade);

	};

}

class ManagementStudent extends Student {

	@Override
	void calculateGrade(double marks) {
		String grade = "";
		if (marks >= 90.0) {
			grade = "A+";
		} else if (marks >= 80.0) {
			grade = "A";
		} else if (marks >= 70.0) {
			grade = "B";
		} else if (marks >= 60.0) {
			grade = "C";
		} else if (marks >= 50.0) {
			grade = "D";
		} else {
			grade = "F";
		}
		System.out.println("The Grade of the Management Student is " + grade);

	};

}

class Execution {
	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the Student : ");
		String name = sc.next();
		System.out.println("Enter the Marks of the Student : ");
		double marks = sc.nextDouble();
		System.out.println("Enter 1 if the Student belongs to Engineering !! ");
		System.out.println("Enter 2 if the Student belongs to Medical !! ");
		System.out.println("Enter 3 if the Student belongs to Management !! ");
		System.out.println("Enter the Choice : ");
		int choice = sc.nextInt();
		Student eng;
		if (choice == 1) {
			eng = new EngineeringStudent();
			eng.calculateGrade(marks);
		} else if (choice == 2) {
			eng = new MedicalStudent();
			eng.calculateGrade(marks);
		} else if (choice == 3) {
			eng = new ManagementStudent();
			eng.calculateGrade(marks);
		} else {
			System.out.println("Incorrect Choice entered !!");
		}
		System.out.println("The Name of the Student is " + name);
		System.out.println("The Marks of the Student is " + marks);

		sc.close();
	}
}
