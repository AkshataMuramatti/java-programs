package com.array;

public class TrappingWater {
	static int trap(int[] arr) {
		int res=0;
		int[] lb=new int[arr.length];
		int[] rb=new int[arr.length];
		lb[0]=arr[0];
		for(int i=1;i<arr.length-1;i++) {
			lb[i]=Math.max(arr[i], arr[i-1]);
			
		}
		rb[arr.length-1]=arr[arr.length-1];
		for(int i=arr.length;i>=0;i--) {
			rb[i]=Math.max(arr[i], rb[i+1]);
				
			}
		for(int i=1;i<arr.length-1;i++) {
			res=res+Math.min(lb[i], rb[i])-arr[i];
		}
		return res;
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,2,0,3,2,5};
System.out.println(trap(arr));
	}

}
