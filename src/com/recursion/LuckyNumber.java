package com.recursion;

public class LuckyNumber {
	static boolean islucky(int n,int counter) {
		if(n<counter) {
			return true;
			
		}
		if(n%counter==0) {
			return false;
			
		}
		return islucky(n-(n/counter),counter+1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(islucky(13,2));
		

	}

}
