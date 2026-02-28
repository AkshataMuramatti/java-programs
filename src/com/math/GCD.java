package com.math;

import java.util.Scanner;

public class GCD {
	static int gcd(int a,int b) {
		int min=0;
		if(a<b) {
			min=a;
		}
		else {
			min=b;
			for(int i=min;i>=1;i--) {
				if(a%i==0 && b%i==0) {
					return i;
				}
			}
		}
		return 1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(gcd(a,b));

	}

}
