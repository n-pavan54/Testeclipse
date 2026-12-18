package com.javafundamentals;

public class MaxVal {

	boolean compare(int a, int b, int c) {
		if (a > b && b > c) {
			return true;
		}
		return false;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MaxVal m = new MaxVal();

		boolean b = m.compare(2, 15, 10);

		System.out.println(b);

	}

}
