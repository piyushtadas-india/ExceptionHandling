package com.nits;

// multiple catch block 

public class MultipleCatchBlock4 
{
	// example of ArithmeticException 

			public static void main(String args[]){
				
				try{
					int result = 10 / 0;
				} 
				catch(ArithmeticException e) {
					System.out.println("cannot divide by zero : "+ e);
				}
				catch(Exception e ){
					System.out.println("exception e " + e);
				}

		}}