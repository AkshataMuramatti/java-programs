package com.recursion;

public class PowerOfEven {
	static long pow(int x,int y) {
		if(y==0) {
			return 1;
			
		}
		if(y%2==0) {
			return pow(x,y/2)*pow(x,y/2);
			
		}
		else {
			return pow(x,y-1)*x;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(pow(5,8));

	}

}
