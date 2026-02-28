package com.recursion;

public class SumOfAllElement {
	static int Sum(int[] arr,int i) {
		if(i==arr.length) {
			return 0;
		}
		return Sum(arr,i+1)+arr[i];
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int[] arr= {1,2,3,4,5};
System.out.println(Sum(arr,0));
	}

}
