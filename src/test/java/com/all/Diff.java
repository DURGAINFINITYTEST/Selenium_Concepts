package com.all;

class Parent {
	public void age() {
		System.out.println("parent");
	}
}

class Child extends Parent {
	public void age() {
		System.out.println("child");

		// Call the parent method
		super.age();
	}
}

class superChild extends Child {
	public void age() {
		System.out.println("superchild");

		// Call the parent method
		super.age();
	}
}

public class Diff {
	public static void main(String[] args) {
		superChild c = new superChild();
		c.age();
		String name ="durga";
		name.concat("prasad");	
		System.out.println(name);
		
	}
}
