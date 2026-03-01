package com.nits.eh;

// 3 Question: Write a Java program that executes code even if an exception occurs using finally.

public class FinallyBlockDemo3 {
	public static void main(String[] args) {
		try {
			int results = 10 / 2;
			System.out.println("Result : - " + results);
			
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero...");
		
		} finally {
			System.out.println("This will always execute...");
		}
	}

}


// Concept:-  The finally block always executes, whether an exception occurs or not.

