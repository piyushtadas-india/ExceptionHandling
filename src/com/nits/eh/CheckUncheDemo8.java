package com.nits.eh;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

//  Question: Write a Java program to show the difference between checked and unchecked exceptions.

public class CheckUncheDemo8 {
	public static void main(String[] args) {
		// Runtime= unchecked Exception ( ArithmateicExcepiton
		// it is causeit by progamming mistake( 10 / 0).

		try {
			int res = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Uncheck / runtime exception handled....");
		}

		// checked Exception (FileNotFounException)
		try {
			Scanner fileReader = new Scanner(new File("nonexistent.txt"));
		} catch (FileNotFoundException e) {
			System.out.println("checked Exception handled...");
		}
	}

}


    //  Concept:

   //  Checked Exception: Caught at compile-time (e.g., FileNotFoundException).

   // Unchecked Exception: Occurs at runtime (e.g., ArithmeticException).






