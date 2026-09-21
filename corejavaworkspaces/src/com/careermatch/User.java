package com.careermatch;

public class User {
	private String userName;
	private int age;
	private Skills[] skills;
	private Intrests[] intrests;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Skills[] getSkills() {
		return skills;
	}

	public void setSkills(Skills[] skills) {
		this.skills = skills;
	}

	public Intrests[] getIntrests() {
		return intrests;
	}

	public void setIntrests(Intrests[] intrests) {
		this.intrests = intrests;
	}

	public User(String userName, int age, Skills[] skills, Intrests[] intrests) {
		this.userName = userName;
		this.age = age;
		this.skills = skills;
		this.intrests = intrests;
	}

	public void displayProfile() {
		System.out.println("======================");
		System.out.println("      User Details  ");
		System.out.println("======================");
		System.out.println("User Name : " + userName);
		System.out.println("Age : " + age);
		System.out.println("===== Skills and Rating ====== ");
		for (Skills skill : skills) {
			skill.displaySkillsAndRating();
		}
		System.out.println("===== Intrests ======");
		for (Intrests intrest : intrests) {
			intrest.displayIntrest();
		}
		System.out.println();
	}

}
