package com.array;

public class MaximumConsecutive {
	static int findMax(int[] arr) {
		int count=0;
		int maxCount=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				count=0;
			}
			else {
				count++;
				maxCount=Math.max(count,maxCount);
			}
		}
		return maxCount;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,0,1,1,1};
		System.out.println(findMax(arr));
		}

	}


