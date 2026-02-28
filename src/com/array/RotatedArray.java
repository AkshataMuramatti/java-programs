package com.array;

public class RotatedArray {
	public static int search(int[] arr,int key) {
		int low=0,high=arr.length-1,mid=0;
		while(low<high) {
			mid=(low+high)/2;
			if(key==arr[mid]) {
				return mid;
				
			}
			else if(arr[low]<arr[mid]) {
				if(key>=arr[low] && key<arr[mid]) {
					high=mid-1;
				}
				else {
					low=mid+1;
				}
			}
			else {
				if(key>arr[mid] && key<=arr[high]) {
					low=mid+1;
				}
				else {
					high=mid-1;
				}
			}
		}
		return -1;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {7,8,1,2,4,5,6};
		int key=5;
		System.out.println(search(arr,key));

	}

}
