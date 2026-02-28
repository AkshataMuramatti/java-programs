package com.math;

import java.util.Scanner;

public class TrailingZero {
	static int trailing(int n) {
		int res=1;
		int powof5=5;
		while(n>powof5) {
			res=res+n/powof5;
			powof5=powof5*5;
		}
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(trailing(n));

	}

}
