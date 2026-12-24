package com.POC;

import java.util.Scanner;

public class SwitchCasePOC {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String Cyn = "";
		double totalbill = 0;
		double vegbill = 0;
		double nonvegbill = 0;
		double dessertbill = 0;
		double sdbill = 0;
		do {
			System.out.println("Please Select the category!");
			System.out.println("1.Veg-Biryani");
			System.out.println("2.Non-Veg Biryani");
			System.out.println("3.Desserts");
			System.out.println("4.Soft Drinks");
			int category = sc.nextInt();

			switch (category) {

			case 1 -> {
				System.out.println("Veg-Biryani");
				String vyn = "";

				do {
					System.out.println("select a veg item from below menu!");

					System.out.println("----- VEG BIRYANI MENU -----");

					System.out.println("1. Veg Dum Biryani - Rs.160");
					System.out.println("2. Paneer Biryani - Rs.190");
					System.out.println("3. Mushroom Biryani - Rs.180");
					System.out.println("4. Kaju Biryani - Rs.210");
					int item = sc.nextInt();

					switch (item) {
					case 1 -> {
						System.out.println("Veg Dum Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double vbprice = 160;
						vegbill = vegbill + quantity * vbprice;
					}
					case 2 -> {
						System.out.println("Paneer Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double pbprice = 190;
						vegbill = vegbill + quantity * pbprice;

					}
					case 3 -> {
						System.out.println("Mushroom Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double mbprice = 180;
						vegbill = vegbill + quantity * mbprice;

					}
					case 4 -> {
						System.out.println("Kaju Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double kjprice = 210;
						vegbill = vegbill + quantity * kjprice;

					}
					default -> System.out.println("Invalid Veg Biryani Choice");
					}
					System.out.println("Do you want to continue?(Y/N)");
					vyn = sc.next();
				} while (vyn.equalsIgnoreCase("y"));
				System.out.println("Total veg Bill :" + vegbill);
				totalbill += vegbill;
				System.out.println("----------------------------------------------------------------------");
				System.out.println("Do you want to continue with category?(Y/N)");
				Cyn = sc.next();

			}
			case 2 -> {
				System.out.println("Non veg-Biryani");
				String nyn = "";

				do {
					System.out.println("----- NON-VEG BIRYANI MENU -----");

					System.out.println("1. Chicken Biryani - Rs.220");
					System.out.println("2. Chicken 65 Biryani - Rs.250");
					System.out.println("3. Mutton Biryani - Rs.300");
					System.out.println("4. Fish Biryani - Rs.260");

					System.out.println("Select non-veg item from Menu");
					int nonvegitems = sc.nextInt();

					switch (nonvegitems) {
					case 1 -> {
						System.out.println("Chicken Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double cbprice = 220;
						nonvegbill += quantity * cbprice;
					}

					case 2 -> {
						System.out.println("Chicken 65 Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double c65price = 250;
						nonvegbill += quantity * c65price;
					}

					case 3 -> {
						System.out.println("Mutton Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double mbprice = 300;
						nonvegbill += quantity * mbprice;
					}

					case 4 -> {
						System.out.println("Fish Biryani");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double fbprice = 260;
						nonvegbill += quantity * fbprice;
					}

					default -> System.out.println("Invalid Non-Veg Biryani Choice");
					}
					System.out.println("Do you want to continue in non-veg section?(Y/N)");
					nyn = sc.next();

				} while (nyn.equalsIgnoreCase("y"));
				System.out.println("total noon-veg bill :" + nonvegbill);

				totalbill += nonvegbill;
				System.out.println("Do you want to continue with another category?(Y/N)");
				Cyn = sc.next();
			}
			case 3 -> {
				System.out.println("Desserts");
				String dyn = "";

				do {

					System.out.println("----- DESSERTS MENU -----");

					System.out.println("1. Gulab Jamun - Rs.60");
					System.out.println("2. Double Ka Meetha - Rs.80");
					System.out.println("3. Chocolate Brownie - Rs.100");
					System.out.println("4. Ice Cream - Rs.70");

					System.out.println("select item from the menu!");
					int ditem = sc.nextInt();
					switch (ditem) {
					case 1 -> {
						System.out.println("Gulab Jamun");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double gjprice = 60;
						dessertbill += quantity * gjprice;
					}
					case 2 -> {
						System.out.println("Double Ka Meetha");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double dkmprice = 80;
						dessertbill += quantity * dkmprice;
					}
					case 3 -> {
						System.out.println("Chocolate Brownie");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double cbprice = 100;
						dessertbill += quantity * cbprice;
					}
					case 4 -> {
						System.out.println("Ice Cream");
						System.out.println("Enter the quantity:");
						int quantity = sc.nextInt();
						double icprice = 70;
						dessertbill += quantity * icprice;
					}
					default -> System.out.println("enter valid choice");
					}
					System.out.println("do you want to continue in dessert section(Y/N)");
					dyn = sc.next();
				} while (dyn.equalsIgnoreCase("y"));
				totalbill += dessertbill;
				System.out.println("total dessert bill:" + dessertbill);
				System.out.println("do you want to continue another category(Y/N)");
				Cyn = sc.next();
			}

			case 4 -> {
				System.out.println("Soft drinks");

				String syn = "";
				do {
					System.out.println("----- SOFT DRINKS MENU -----");
					System.out.println("1. Water Bottle - Rs.20");
					System.out.println("2. Soft Drink - Rs.40");
					System.out.println("3. Sweet Lassi - Rs.60");
					System.out.println("4. Cold Coffee - Rs.90");

					System.out.println("Enter your choice:");
					int drinkItems = sc.nextInt();
					switch (drinkItems) {
					case 1 -> {
						System.out.println("Water Bottle");
						double wbprice = 20;
						System.out.println("enter quantity:");
						int quantity = sc.nextInt();
						sdbill += wbprice * quantity;
					}
					case 2 -> {
						System.out.println("Soft drink");
						double sdprice = 40;
						System.out.println("enter quantity:");
						int quantity = sc.nextInt();
						sdbill += sdprice * quantity;

					}
					case 3 -> {
						System.out.println("Sweet lassi");
						double slprice = 60;
						System.out.println("enter quantity:");
						int quantity = sc.nextInt();
						sdbill += slprice * quantity;

					}
					case 4 -> {
						System.out.println("cold coffee");
						double ccprice = 90;
						System.out.println("enter quantity:");
						int quantity = sc.nextInt();
						sdbill += ccprice * quantity;

					}
					default -> System.out.println("enter the valid choice!");
					}
					System.out.println("do you want to continue in the soft drink section?(Y/N)");
					syn = sc.next();
				} while (syn.equalsIgnoreCase("y"));
				System.out.println("the soft drink bill:" + sdbill);
				totalbill += sdbill;
				System.out.println("do you want to continue in Another Category(Y/N)");
				Cyn = sc.next();
			}
			default -> System.out.println("Selected Category should be present in the menu!! ");
			}

		} while (Cyn.equalsIgnoreCase("y"));

		double gst = totalbill * 0.05;
		double finalbill = totalbill + gst;
		System.out.println("========== FINAL INVOICE ==========");
		System.out.println("Veg Biryani : " + vegbill);
		System.out.println("Non-Veg     : " + nonvegbill);
		System.out.println("Desserts    : " + dessertbill);
		System.out.println("Soft Drinks : " + sdbill);
		System.out.println("-----------------------------------");
		System.out.println("Subtotal    : " + totalbill);
		System.out.println("GST (5%)    : " + gst);
		System.out.println("Grand Total : " + finalbill);
		System.out.println("Thank You! Visit Again.");

	}

}
