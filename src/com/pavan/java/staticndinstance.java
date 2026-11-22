package com.pavan.java;

public class staticndinstance {
	 static int x=0;
	
	{
		 x=x+1;
		System.out.println("the count is:"+ x);

	}

	public static void main(String[] args) {
		staticndinstance a=new staticndinstance();
//		System.out.println(a.x);
		staticndinstance b=new staticndinstance();
		staticndinstance c=new staticndinstance();

//		System.out.println(b.x);
//		System.out.println(c.x);
		
		// TODO Auto-generated method stub

	}

}
