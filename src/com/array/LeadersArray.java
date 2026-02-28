package com.array;

public class LeadersArray {
	static void leaderarray(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			boolean isleader=true;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]>=arr[i]) {
					isleader=false;
					break;
				}
			}
			if(isleader==true) {
				System.out.print(arr[i]+"");
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {8,11,5,11,7,6,3};
		leaderarray(arr);
	}

}
