package com.array;

public class MoveZeroEnd {
	static void movezeros(int[] arr) {
		int size=arr.length;
		if(size==0 || size==1) {
			return;
		}
		int nz=0,z=0;
		while(nz<size) {
			if(arr[nz]!=0) {
				int temp=arr[nz];
				arr[nz]=arr[z];
				arr[z]=temp;
				nz++;
				z++;
			}else {
				nz++;
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,22,0,8,0,5,0};
		movezeros(arr);
		for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+"");
		}

	}

}
