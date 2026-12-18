package com.javafundamentals;

public class Ternary2 {
	public static void main(String args[]) {
		int n=22;
		
//		String ans=(n>0)?(n!=0?"positive":"negative"):(n!=0?"negative":"zero");
		String ans=(n>0)?"positive":(n<0)?"negative":"zero";
		System.out.println(ans);
	}

}
