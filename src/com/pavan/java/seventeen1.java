package com.pavan.java;

public class seventeen1 {
	
	static seventeen1 s=new seventeen1();
	static {
		method1();
	}
	 static void method1() {
		 
		System.out.println("static method one printed");
		method2();
		
	}
	 static void method2() {
		System.out.println("static method two printed 1");
		s.method3();
		
	}
	void method3() {
		System.out.println("instance method one printed 1");
		s.method4();
//		method2();
		
	}
	void method4() {
		System.out.println("instance method two printed");
		
	}

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub

	}

}
