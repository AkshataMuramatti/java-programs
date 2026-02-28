package com.array;

public class AllocateBooks {
	static boolean isPossiblesoul(int[] arr,int b,int m) {
		int students=1;
		int spc=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>m) {
				return false;
			}
			if(spc+arr[i]<m) {
				spc=spc+arr[i];
				
			}
			else {
				students++;
				if(students>b) {
					return false;
					
				}
				spc=arr[i];
			}
		}
		return true;
		
	}
	
	static int maxpage(int[] arr,int b) {
		if(b>arr.length) {
			return -1;
		}
		int l=arr[0],h=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<l) {
				l=arr[i];
			}
			h=h+arr[i];
		}
		int res=-1;
		while(l<h) {
			int m=(l+h)/2;
			
		if(isPossiblesoul(arr,b,m) ==true) {
			res=m;
			h=m-1;
		}
		else {
			l=m+1;
		}
		}
		return res;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {12,34,67,90};
int b=2;
System.out.println(maxpage(arr,b));
	}

}
