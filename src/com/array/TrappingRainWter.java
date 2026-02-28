package com.array;

public class TrappingRainWter {
	static int trappingwater(int[] arr) {
		int res=0;
		for(int i=1;i<arr.length;i++) {
			int lb=arr[i];
			for(int j=0;j<i;j++) {
				if(arr[j]>lb) {
					lb=arr[j];
				}
				
				
			}
			int rb=arr[i];
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]>rb) {
					rb=arr[j];
				}
			}int wl;
			if(rb>lb) {
				wl=lb;
				
			}else {
				wl=rb;
			}
			int tw=wl-arr[i];
			res=res+tw;
			}
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,2,0,3,2,5,3};
		System.out.println(trappingwater(arr));

	}

}
