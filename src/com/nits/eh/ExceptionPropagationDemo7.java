package com.nits.eh;

//  Question: Write a Java program to demonstrate exception propagation.

public class ExceptionPropagationDemo7 {
    static void methodA() {
    	int resulta = 10/0;  // Exception occurs here
    }
    
    static void methodB() {
    	methodA();  // calls methodA
    }
    
    public static void main(String[] args) {
		try {
			methodB(); // call mehtodB
		} catch (ArithmeticException e) {
			System.out.println("exception handling in main...");
		}
	}
}



// Concept: Exceptions propagate (travel) from one method to another until they are caught.

