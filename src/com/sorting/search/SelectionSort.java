package com.sorting.search;

public class SelectionSort {
	static void selection(int[] arr) {
		int n=arr.length;
		for(int i=0;i<n-1;i++) {
			int min_index=i;
			for(int j=i+1;j<n;j++) {
				if(arr[j]<arr[min_index]) {
					min_index=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[min_index];
			arr[min_index]=temp;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {64,25,12,22,11};
		selection(arr);
		for(int val:arr) {
			System.out.println(val+"");
		}
		
		

	}

}
