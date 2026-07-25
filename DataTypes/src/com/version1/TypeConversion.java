package com.version1;
public class TypeConversion {
	public static void main(String[] args) {
		
		int x = 1045236; //4 bytes source
		double y = x; //8 bytes destination Implicit type conversion
		System.out.println(y);
		
		
		double m = 4583.12456398; //8 bytes source
		short n =  (short)m; //2 bytes destination Explicit type conversion
		System.out.println(n);
		

	}
}
