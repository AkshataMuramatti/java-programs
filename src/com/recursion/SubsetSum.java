package com.recursion;

public class SubsetSum {
	static int countsubset(int[] arr,int sum,int i) {
		if(sum==0) {
			return 1;
		}
		if(sum<0) {
			return 0;
		}
		if(i==arr.length) {
			return 0;
		}
		return countsubset(arr,sum-arr[i],i+1)+countsubset(arr,sum,i+1);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {20,10,15,5};
		System.out.println(countsubset(arr,25,0));

	}

}
