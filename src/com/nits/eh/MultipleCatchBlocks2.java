package com.nits.eh;
 // 2  Question: Write a Java program to catch multiple exceptions.
public class MultipleCatchBlocks2 {
	public static void main(String[] args) {
		try {
			int arr[] = { 10, 20, 30 };
			System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
		} catch (ArithmeticException e) {
			System.out.println(" Arithmetic Exception occurred. : -" + e);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(" Array index out of Bounds.." + e);
		} catch (Exception e) {
			System.out.println(" Some other exception occurred..");
		}

	}

}


// Concept:-  Multiple catch blocks allow handling different exceptions separately.

