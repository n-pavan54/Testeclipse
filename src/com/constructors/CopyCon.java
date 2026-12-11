package com.constructors;

public class CopyCon {
	String name;
	int age;
	CopyCon(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	CopyCon(CopyCon con){
		this.name=con.name;
		this.age=con.age;
	}
	void display() {
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
	}

	public static void main(String[] args) {
		CopyCon c=new CopyCon("PAVAN NERELLA",23);
		CopyCon c1=new CopyCon(c);
		c1.display();
	}

}
