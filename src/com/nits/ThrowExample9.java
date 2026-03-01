package com.nits;

import java.util.Scanner;

//throw example
//handling code by using try- catch block 
//it is user = custom exception 

class YoungAgeExceptions extends RuntimeException {
	YoungAgeExceptions(String msg) {
		super(msg);
	}
}

class ThrowExample9 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your Age : ");

		int age = s.nextInt();
		try {
			if (age < 18) {
				// we can create manually exception obj and exception will be pass by JVM .
				throw new YoungAgeExceptions("you are not eligible for voting");
			} else {
				System.out.println("you can vote successfully");
			}
		} catch (YoungAgeExceptions e) {
			e.printStackTrace();
		}
		System.out.println("End");
	}
}