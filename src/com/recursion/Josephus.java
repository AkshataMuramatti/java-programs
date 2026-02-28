package com.recursion;

import java.util.Scanner;

public class Josephus {
	static int jos(int n,int k) {
		if(n==1) {
			return 0;
		}
		return(jos(n-1,k)+k)%n;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();
		System.out.println("the right position is"+jos(n,k));

	}

}
