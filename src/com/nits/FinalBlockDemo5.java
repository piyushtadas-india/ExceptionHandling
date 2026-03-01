package com.nits;

// finally block example

public class FinalBlockDemo5 {
	public static void main(String[] args) {

		try {
			int a = 10, b = 0, c;
			c = a / b;
			System.out.println(c);
		}

		catch (Exception e) {
			e.printStackTrace();
		}

		finally {
			System.out.println("finally block always execute");
		}

	}

}
