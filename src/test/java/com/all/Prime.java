package com.all;





public class Prime {
	
	
	private int age;

	private String name;
	
	
	public int getAge() {
		return age;
	}




	public void setAge(int age) {
		this.age = age;
	}




	public String getName() {
		return name;
	}




	public void setName(String name) {
		this.name = name;
	}




	
	
	
	
	public static void main(String[] args) {
		
		Prime p=new Prime();
		
			p.setAge(25);
			p.setName("durga");
		System.out.println(p.getAge());
		System.out.println(p.getName());
		
		
		
		

	}
}