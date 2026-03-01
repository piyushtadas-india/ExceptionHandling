package com.nits;

import java.util.Scanner;

// throw example
// without handling code 

class YoungAgeException extends RuntimeException {
	YoungAgeException(String msg) {
		super(msg);
	}
}

class ThrowExample8 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your Age : ");

		int age = s.nextInt();
		if (age < 18) {
			throw new YoungAgeException("you are not eligible for voting");
		} else {
			System.out.println("you can vote successfully");
		}
	}
}