package com.nits.eh;

// Custom Exception (User-Defined Exception)

//  Question: Write a Java program to create and use a custom exception for invalid balance withdrawal.


// custom Exception class
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String massage){
		super(massage);  // super(message) calls the parent class (Exception) constructor, which stores the error message.
	}
}

public class CustomExceptionDemo6 {
  static void withdraw (double balance, double amount) throws InsufficientBalanceException
  {
	  if (amount > balance ){
		  throw new InsufficientBalanceException("insufficient balance excpeiton .. ");
	 } else {
		 System.out.println("withdrawal successfully...");
	 }
  }
  
  public static void main(String[] args) {
	try {
		withdraw(500, 1000);
	} catch(InsufficientBalanceException e) {
		System.out.println(e.toString());
	}
}
  
}



//  Since this is a checked exception, it must either be:

//   Handled using try-catch .

//   Declared with throws 

