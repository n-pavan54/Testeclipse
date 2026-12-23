package com.statements;

import java.util.Scanner;

public class SwitchNewStatusCodes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		char yn;

		do {

			System.out.println("Enter your status code from below:");

			System.out.println("200 " + "201" + " 204" + " 400" + " 401" + " 403" + " 404" + " 405" + " 409" + " 500");

			int statuscode = sc.nextInt();

			switch (statuscode) {

			case 200 -> {
				System.out.println("OK");
				System.out.println("Data retrieved successfully.");
			}
			case 201 -> {
				System.out.println("Created");
				System.out.println("New record inserted sucessfully.");
			}
			case 204 -> {
				System.out.println("No content");
				System.out.println("deleted or updated sucessfully without response body");

			}
			case 400 -> {
				System.out.println("Bad Request");
				System.out.println("invalid input from the client");
			}
			case 401 -> {
				System.out.println("Unauthorized");
				System.out.println("User is not authenticated");
			}
			case 403 -> {
				System.out.println("forbidden");
				System.out.println("user has no permission");
			}
			case 404 -> {
				System.out.println("Not Found");
				System.out.println("Requested records not exist");
			}
			case 405 -> {
				System.out.println("Method not allowed");
				System.out.println("wrong http method used");
			}
			case 409 -> {
				System.out.println("Conflict");
				System.out.println("Request conflicts with existing data");
			}
			case 500 -> {
				System.out.println("Internal server error");
				System.out.println("unexpected server side failuree!");
			}
			default -> {
				System.out.println("Out of range entered");
				System.out.println("Please check and re-enter");

			}

			}
			System.out.println("Do you want to continue??(Y/N)");
			yn = sc.next().charAt(0);

		} while (yn == 'y');

		System.out.println("exited from the menu section");

	}

}
