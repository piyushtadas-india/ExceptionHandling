package com.nits;

public class MethodToPrintExH7 {

	// methos to print exception handling

	public static void main(String[] args) {

		try {
			int a = 10, b = 0, c;
			c = a / b;
			System.out.println(c);
		} catch (Exception e) {

			// 1] printStackTrace() :- print complete details or it provide all information
			// of exception
			// it print all excepiton name , msg , stack trace.
			e.printStackTrace();
			// System.out.println(e);

			// 2] toString() :- it print exception name with msg
			// not print stack trace
			// System.out.println(e.toString());

			// 3] getMessage() :- it print shot description of exceptions
			// not print exception name , not print stack trace
			// System.out.println(e.getMessage());
		}
	}
}
