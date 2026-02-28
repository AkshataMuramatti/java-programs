package com.sorting.search;

public class InsertionSort {
	void sort(int arr[]) {
		int n=arr.length;
		for(int i=0;i<n;i++) {
			int key=arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j=j-1;
			}
			arr[j+1]=key;
		}
	}
	static void printArray(int arr[]) {
		int n=arr.length;
		for(int i=0;i<n;i++) {
			System.out.println("ch");
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int arr[]= {12,11,13,5,6};
		InsertionSort obj=new InsertionSort();
		obj.sort(arr);
		printArray(arr);// TODO Auto-generated method stub

	}

}
