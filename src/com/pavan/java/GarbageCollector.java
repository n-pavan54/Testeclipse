package com.pavan.java;

public class GarbageCollector {
	@Override
	protected void finalize() throws Throwable {
		
		System.out.println("finalize method called ");
	}
	void method() {
		System.out.println("entered");
		GarbageCollector g=new GarbageCollector();
		System.out.println("exited");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		GarbageCollector a=new GarbageCollector();
		GarbageCollector b=new GarbageCollector();
		GarbageCollector c=new GarbageCollector();
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		a=null;
		b=c;
		b.method();
		new GarbageCollector().method();
		System.out.println(b);
		System.out.println(c);
		
		System.out.println(a);
		System.gc();
		
		

	}

}
