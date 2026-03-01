package com.nits.eh;

// 1  Q:- Write a Java program to handle division by zero exception
//   Try-Catch Example

public class TryCatchDemo1 {
	public static void main(String[] args) {
		try { // try block is used to write risky code
			int result = 10 / 0;
			System.out.println(result);
		} catch (Exception e) {
			System.out.println("Cannot divide by zero...");
		}

	}

}

// Concept :-  Catches ArithmeticException and prevents program crash.