package com.recursion;

public class Fibonaci {
	static int fibo(int n) {
		if(n==1 || n==2) {
			return n;
		}
		return fibo(n-1) + fibo(n-2);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		 for (int i = 1; i <= n; i++) {

	            System.out.print(fibo(i) + " ");
	        }
		

	}

}
