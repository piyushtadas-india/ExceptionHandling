package com.nits.eh;

// Question: Write a Java program that declares an exception using throws.

public class ThrowsDemo5 {
	static void divide() throws ArithmeticException {
		int resultt = 10 / 0; // will throw ArithmeticException
		System.out.println(resultt);
	}

	public static void main(String[] args) {
		try {
			divide();
		} catch (ArithmeticException e) {
			System.out.println(" Exception handled.." + e);
		}
	}

}


// Concept:- The throws keyword declares that a method might throw an exception.