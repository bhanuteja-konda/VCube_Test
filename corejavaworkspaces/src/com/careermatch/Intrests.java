package com.careermatch;

public class Intrests {
	private String intrests;

	public String getIntrests() {
		return intrests;
	}

	public void setIntrests(String intrests) {
		this.intrests = intrests;
	}

	public Intrests(String intrests) {
		this.intrests = intrests;
	}

	public void displayIntrest() {
		System.out.println("Intrests : " + intrests);
	}

}
