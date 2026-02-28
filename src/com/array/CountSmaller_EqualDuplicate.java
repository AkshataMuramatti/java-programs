package com.array;

//Duplicates exists

public class CountSmaller_EqualDuplicate {
	
	static int countsamaller_equal(int[] arr,int key) {
			int low=0,high=arr.length-1,mid=0;
			while(low<high) {
				mid=(low+high)/2;
				if(key==arr[mid]) {
					while(mid+1<arr.length  && arr[mid+1]==key) {
						mid++;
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
			return mid+1;
		}
		
		public static void main(String[] args) {
			int[] arr= {2,6,12,18,21,26,26,26};
			int key=26;
			System.out.println(countsamaller_equal(arr,key));

	}

}
