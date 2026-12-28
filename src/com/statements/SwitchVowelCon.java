package com.statements;

import java.util.Scanner;

public class SwitchVowelCon {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the character: ");
		char c = sc.next().charAt(0);
		String res = switch (Character.toLowerCase(c)) {
		case 'a', 'e', 'i', 'o', 'u' -> "Vowel";
		default -> "consonent";
		};
		System.out.println(res);
	}

}
