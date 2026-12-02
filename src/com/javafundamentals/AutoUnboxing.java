package com.javafundamentals;

public class AutoUnboxing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Byte b = 10;
		Short s = 20;
		Integer i = 30;
		Long l = 400L;
		Float f = 50.5f;
		Double d = 60.5;
		Character c = 'A';
		Boolean bool = true;

		byte byteValue = b;
		short shortValue = s;
		int intValue = i;
		long longValue = l;
		float floatValue = f;
		double doubleValue = d;
		char charValue = c;
		boolean booleanValue = bool;

		System.out.println("byte: " + byteValue);
		System.out.println("short: " + shortValue);
		System.out.println("int: " + intValue);
		System.out.println("long: " + longValue);
		System.out.println("float: " + floatValue);
		System.out.println("double: " + doubleValue);
		System.out.println("char: " + charValue);
		System.out.println("boolean: " + booleanValue);

	}

}
