package com.array;

public class MedianPart2 {
	static float findMedian(int[] arr1,int[] arr2) {
		if(arr2.length< arr1.length) {
			return findMedian(arr1,arr2);
			
		}
		int low=0,high=arr1.length;
		while(low<high) {
			int m1=(low+high)/2;
			int m2=(arr1.length+arr2.length+1)/2 -m1;
			
			int low1=(m1==0)?Integer.MIN_VALUE:arr1[m1-1];
			int r1=(m1==arr1.length)?Integer.MAX_VALUE:arr1[m1];
			
			int low2=(m2==0)?Integer.MIN_VALUE:arr1[m2-1];
			int r2=(m2==arr1.length)?Integer.MAX_VALUE:arr1[m2];
			
			if(low1<r2 && low2<=r1) {
				if((arr1.length + arr2.length)%2==0) {
					return Integer.max(low1,low2)+Integer.min(r1, r2)/2;
				}else{
					return (float)(Integer.max(low1,low2));
					
				}
			}
			else if(low2>r1) {
				low=m1+1;
			}else {
				high=m1-1;
			}
			
		}
		return 0.0f;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1= {1,3,8,17};
		int[] arr2= {5,6,7,19,21,25};
		System.out.println(findMedian(arr1,arr2));

	}

}
