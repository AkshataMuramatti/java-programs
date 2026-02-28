package com.recursion;

public class TowerOfHanoi {
	static void tower(int n ,char src,char aux,char dest) {
		if(n==1) {
			System.out.println(src+" ->"+dest);
			return;
		}
		tower(n-1,src,dest,aux);
		tower(1,src,aux,aux);
		tower(n-1,aux,src,dest);
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 tower(3,'a','b','c');

	}

}
