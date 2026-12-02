package com.javafundamentals;

public class ManualUnboxing {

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

		byte byteValue = b.byteValue();
		short shortValue = s.shortValue();
		int intValue = i.intValue();
		long longValue = l.longValue();
		float floatValue = f.floatValue();
		double doubleValue = d.doubleValue();
		char charValue = c.charValue();
		boolean booleanValue = bool.booleanValue();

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
