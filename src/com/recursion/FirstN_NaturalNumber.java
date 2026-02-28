package com.recursion;

public class FirstN_NaturalNumber {
	public static int PrintN(int n) {
		if(n==0) {
			return 1;
		}
		return PrintN(n-1);
	//System.out.println(n);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.out.println(PrintN(5));

	}

}
