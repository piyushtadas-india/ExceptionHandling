package com.nits.eh;

// 4] Question: Write a Java program to use throw to manually throw an exception when age is less than 18.

public class ThrowDemo4 {
	static void checkAge(int age) {
		if (age < 18) {
			throw new ArithmeticException("Age must be 18 or above..");
		} else {
			System.out.println("you are eligible....");
		}
	}

	public static void main(String[] args) {
		checkAge(16); // This will Throw an exception
	}

}


//  Concept:- The throw keyword manually generates an exception.