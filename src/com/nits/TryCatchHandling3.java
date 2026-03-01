package com.nits;

// try - catch handling

public class TryCatchHandling3 
{
public static void main(String[] args) {
		
		try {
			int a = 10, b=0, c;
			c= a/b;
			System.out.println(c);
		}
		catch(Exception f) {
			System.out.println("you cannot divide by zero"+ f);
		}
	}
}