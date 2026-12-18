package com.javafundamentals;

public class Ternary4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=1099,b=380,c=240;
		int smax=(a>b&&a>c)?
				(b>c?b:c):
				(b>c&&b>a)?(c>a?c:a):c>b&&c<a?c:b;
		System.out.println(smax);

	}

}
