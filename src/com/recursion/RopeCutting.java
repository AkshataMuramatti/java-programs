package com.recursion;

public class RopeCutting {
	static int maxpices(int n,int a,int b,int c) {
		if(n==0) {
			return 0;
			
		}else if(n<0) {
			return -1;
		}
		int temp1=maxpices(n-a,a,b,c);
		int temp2=maxpices(n-b,a,b,c);
		int temp3=maxpices(n-c,a,b,c);
		int pices=Math.max(temp3, Math.max(temp1, temp2));
		if(pices==1) {
			return -1;
		}
		return pices+1;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(maxpices(15,5,8,7));

	}

}
