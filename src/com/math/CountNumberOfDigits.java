package com.math;

import java.util.Scanner;

public class CountNumberOfDigits {
	static int countdigits(int n) {
		int count=0;
		while(n!=0) {
			n=n/10;
			count++;
			
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		System.out.println(countdigits(n));

	}

}
