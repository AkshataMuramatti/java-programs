package com.array;

public class SlidingWindowTech {
	static int maxSubArray(int[] arr ,int k) {
		int wsum=0;
		int msum=Integer.MIN_VALUE;
		for(int i=0;i<k;i++) {
			wsum+=arr[i];
			
			
		}
		for(int i=k;i<arr.length;i++) {
			wsum=wsum-arr[i-k]+arr[i];
			msum=Math.max(msum, wsum);
		}
		return msum;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {2,9,31,-4,21,7};
		int k=3;
		System.out.println(maxSubArray(a,k));

	}

}
