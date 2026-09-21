package com.careermatch;

public class Skills {

	private String name;
	private int rating;

	public Skills(String name, int rating) {
		this.name = name;
		this.rating = rating;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public void displaySkillsAndRating() {
		System.out.println(name + " : " + rating);
	}
}
