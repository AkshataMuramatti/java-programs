package com.sorting.search;

public class BinarySearch {
	public static int binarysearch(int[] arr,int key) {
		int low=0,high=arr.length-1,mid=0;
		while(low<high) {
			mid=(low+high)/2;
			if(key==arr[mid]) {
				return mid;
			}else if(arr[mid]<key){
				low=mid+1;	
			}
			else {
				high=mid-1;
			
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,5,2,6,12,15,16,30};
		int key1=25;
		int key=15;
		
	System.out.println(binarysearch(arr,key1));
	System.out.println(binarysearch(arr,key));
	

	}

}
