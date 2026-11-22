package com.pavan.java;

public class seventeen11 {

	public static void method1() {
		System.out.println("static method one printed");
		
	}
	public static void method2() {
		System.out.println("static method two printed");
		
	}
	void method3() {
		System.out.println("instance method one printed");
		
	}
	void method4() {
		System.out.println("instance method two printed");
		
	}

	public static void main(String[] args) {
		method1();
		method2();
		seventeen11 i=new seventeen11();
		i.method3();
		i.method4();
		
		// TODO Auto-generated method stub

	}

}
