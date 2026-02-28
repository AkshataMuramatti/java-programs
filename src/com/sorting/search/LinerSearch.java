package com.sorting.search;

public class LinerSearch {
	public static int  liner(int[] arr,int key) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				return i;
			}
			
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {50,10,23,40,60};
		int key=40;
		System.out.println(liner(a,key));

	}

}
