package com.array;

public class FrequencyElements {
	static void frequency(int[] arr) {
		int freq=1;
		int i=0;
		while(i<arr.length) {
			while(i<arr.length && arr[i]==arr[i-1]) {
				freq++;
				i++;
			}
			System.out.println(arr[i-1]+""+freq);
			freq=1;
			i++;
			if(arr.length==1 || arr [i-1]!=arr[i-2]) {
				System.out.println(arr[i-1]+""+freq);
					
				}
				
			}
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {20,20,30,30,30,30};
		frequency(arr);

	}

}
