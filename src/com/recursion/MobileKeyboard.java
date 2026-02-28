package com.recursion;

import java.util.Scanner;

public class MobileKeyboard {
	static String[] keypad= {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
	static void possibleWord(String s,String ans) {
		if(s.length()==0) {
			System.out.println(ans);
			return;
		}
		String key=keypad[s.charAt(0)-48];
		for(int i=0;i<key.length();i++) {
			possibleWord(s.substring(1),ans+key.charAt(i));
		}
			
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		possibleWord(s,"");

	}

}
