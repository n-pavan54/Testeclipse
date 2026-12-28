package com.statements;

import java.util.Scanner;

public class VowelCons02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String c = sc.next();
		int n = c.length();
		int vcount = 0;
		int ccount = 0;
		for (int i = 0; i < n; i++) {
			if (c.charAt(i) == 'A' || c.charAt(i) == 'E' || c.charAt(i) == 'I' || c.charAt(i) == 'O'
					|| c.charAt(i) == 'U' || c.charAt(i) == 'a' || c.charAt(i) == 'e' || c.charAt(i) == 'i'
					|| c.charAt(i) == 'o' || c.charAt(i) == 'u') {
				vcount++;
			} else {
				ccount++;
			}
		}
		System.out.println("The vowels are: " + vcount);
		System.out.println("The Consonents are: " + ccount);

	}

}
