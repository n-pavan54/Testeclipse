package com.statements;

import java.util.Scanner;

public class TraficSignals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the color name:");
		String color = sc.next().toLowerCase();
		String res = switch (color) {
		case "red" -> "Stop";
		case "yellow" -> "Ready to go";
		case "green" -> "Goo";
		default -> "enter correct color!";
		};
		System.out.println("the " + color + " color means:" + res);

	}

}
