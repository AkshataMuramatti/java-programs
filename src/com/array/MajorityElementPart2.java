package com.array;

public class MajorityElementPart2 {
	static int majorityelement(int[] arr) {
		int maj=arr[0];
		int count=1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==maj) {
				count++;
				
			}
			else {
				count--;
			}
			if(count==0) {
				maj=arr[i];
				count=1;
			}
		}
		return maj;
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,2,3};

		System.out.println(majorityelement(arr));

	}

}
