package com.methods.java;

public class EvenOddMethod7 {
	
	
	void checkEvenOdd(int number) {
		if(number%2==0) {
			System.out.println("the number is even!!");
		}else {
			System.out.println("the number is odd!!");
		}
		
	}

	public static void main(String[] args) {

		EvenOddMethod7 e=new EvenOddMethod7();
		e.checkEvenOdd(1234);
		
	}

}
