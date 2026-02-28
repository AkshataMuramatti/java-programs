package com.array;

public class MaxSubArray {
	static int maxSub(int[]arr) {
		int maxsum=arr[0];
		int sum=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(sum>=0) {
				sum+=arr[i];
				
			}
			else {
				sum=arr[i];
			}
			if(sum>maxsum) {
				maxsum=sum;
			}
		}
		return maxsum;
	}
 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int[] arr= {5,6,-3,7,-13,8,-2,5,-6,7,-11,3,10,-10,-6,-10,7,2};
		//int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(maxSub(arr));

	}

}
