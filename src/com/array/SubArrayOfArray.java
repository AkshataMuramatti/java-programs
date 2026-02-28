package com.array;

public class SubArrayOfArray {
	static void SubArray(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i;i<arr.length;j++) {
				for(int k=i;k<=j;k++) {
					System.out.print(arr[k]+" ");
				}
				System.out.println();
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
		SubArray(arr);
		for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+"");
		}

	}

}
