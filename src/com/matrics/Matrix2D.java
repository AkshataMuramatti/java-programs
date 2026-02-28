package com.matrics;

public class Matrix2D {
	static boolean searchMatrix(int[][] arr,int target) {
		int i=0,j=arr[0].length-1;
		while(i<arr.length && j>=0) {
			if(arr[i][j]==target) {
				return true;
				
			}
			else if(target< arr[i][j]) {
				j--;
			}
			else {
				i++;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
		int n=5;
		System.out.println(searchMatrix(arr,n));
		

	}

}
