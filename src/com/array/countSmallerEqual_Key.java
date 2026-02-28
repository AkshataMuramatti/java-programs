package com.array;
//case 3-key does not exits

public class countSmallerEqual_Key {
	static int countsamaller_equal(int[] arr,int key) {
		int low=0,high=arr.length-1,mid=0;
		while(low<high) {
			mid=(low+high)/2;
			if(key==arr[mid]) {
				while(mid+1<arr.length &&arr[mid+1]==key) {
					
				}
				break;
				
			}
			else if(key<arr[mid]){
				high=mid-1;
			}
			else {
				low=mid+1;
			}
			
		}
		if(arr[mid]>key) {
			return mid;
		}
		else {
			return mid+1;
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,6,12,24,26,26,28,30};
		int key=25;
		System.out.println(countsamaller_equal(arr,key));

	}

}
