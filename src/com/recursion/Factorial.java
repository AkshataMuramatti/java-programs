package com.recursion;

public class Factorial {
	static int fac(int n) {
		if(n==0 ||n==1) {
			return 1;
			
		}
		return n*fac(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n= 5;
		System.out.println(fac(n));
		

	}

}
