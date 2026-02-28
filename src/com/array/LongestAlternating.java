package com.array;

public class LongestAlternating {
	static int longestSubarray(int[] arr) {
		int count=1;
		int maxCount=1;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]%2==0 && arr[i-1]%2!=0 || arr[i]%2==0 && arr[i-1]%2==0) {
				count++;
				maxCount=Math.max(maxCount, count);
			}
			else {
				count=1;
			}
		}
		return maxCount;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {8,10,13,14,6,5};

		System.out.println(longestSubarray(arr));


	}

}
