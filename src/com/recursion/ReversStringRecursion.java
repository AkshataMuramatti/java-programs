package com.recursion;

import java.util.Scanner;

public class ReversStringRecursion {
	static String revers(String s, String r ,int i) {
		if(i<0) {
			return r;
			
		}
		return revers(s,r+s.charAt(i),i-1);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		System.out.println(revers(s," ",s.length()-1));

	}

}
