package com.all;

public class more {

	int add(int a, int b) {

		return a + b;
		

	}

	double add(double a, double b) {

		return a + b;

	}

	String add(String firstName, String lastName) {

		return firstName + " " + lastName;

	}

	public static void main(String[] args) {

		more m = new more();
	
		System.out.println(m.add(3.2, 4.5));
		System.out.println(m.add(1, 9));
		System.out.println(m.add("hi", "there!"));

	}

}
