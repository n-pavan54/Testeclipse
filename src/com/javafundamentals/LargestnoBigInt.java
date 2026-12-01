package com.javafundamentals;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.math.BigDecimal;

public class LargestnoBigInt {

	public static void main(String[] args) {
		BigInteger num1 =new BigInteger("2000000000990000000000");
		BigInteger num2=new BigInteger("2000000000000033330000");
		

//		Addition
		System.out.println("Addition of Two BigIntegers ="+num1.add(num2));
//		Substraction
		System.out.println("Substraction of Two BigIntegers ="+num1.subtract(num2));
//		Multiplication
		System.out.println("Multiplication of Two BigIntegers ="+num1.multiply(num2));
//		Division
		System.out.println("Division of Two BigIntegers ="+num1.divide(num2));
		System.out.println("-----------------------------------------------------------------------------------");
		
		BigDecimal num3=new BigDecimal("2000000.4444456700");
		BigDecimal num4=new BigDecimal("20000.0000123334");
		
		System.out.println("Addition of Two BigDecimals ="+num3.add(num4));
		
		System.out.println("Addition of Two BigDecimals ="+num3.subtract(num4));

		System.out.println("Addition of Two BigDecimals ="+num3.multiply(num4));
		try {
		System.out.println("Addition of Two BigDecimals ="+num3.divide(num4,6,RoundingMode.HALF_UP));
		
		}catch(ArithmeticException e){
//			System.out.println(e.getMessage());
			
		}

		
			

	}

}

