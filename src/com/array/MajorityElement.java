package com.array;

public class MajorityElement {
	static int majority(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			int count=1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					return arr[i];
					
				}
			}
         
	}
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {8,5,8,1,2,8,8};
		//int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(majority(arr));

		

	}

}
