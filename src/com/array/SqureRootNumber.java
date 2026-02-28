package com.array;

public class SqureRootNumber {
	static int squereroot(int n) {
		if(n==1 || n==0) {
			return n;
			
		}
		int l=2,h=n/2;
		int res=0;
		while(l<=h) {
			int m=(l+h)/2;
			if(m*m==n) {
				return m;
			}
			else if(m*m<n) {
				l=m+1;
				res=m;
				
			}
			else {
				h=m-1;
			}
		}
		return res;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=24;
		System.out.print(squereroot(n));

	}

}
