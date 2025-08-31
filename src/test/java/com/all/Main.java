package com.all;

class Animal {
	void sound() {
		System.out.println("Some sound");
	}
}

class Dog extends Animal {
	void sound() {
		System.out.println("Bark");
	}
}

public class Main {
	public static void main(String[] args) {
		Animal a = new Dog(); // polymorphism
		a.sound();
	}
}