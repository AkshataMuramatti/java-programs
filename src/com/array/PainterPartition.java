package com.array;

public class PainterPartition {
	static boolean isPossibleSolu(int[] arr,int b,int m) {
		int painters=1;
		int pbc=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>m) {
				return false;
			}
			if(pbc+arr[i]<=m) {
				pbc=pbc+arr[i];
				
			}
			else {
				painters++;
			
				if(painters>arr[i]){
					return false;
					
					
				}
				pbc=arr[i];
			}
			
		}
		return true;
	}
	static int maxTime(int[] arr,int a,int b) {
		int l=0,h=0;
for(int i=0;i<arr.length;i++) {
	h=h+arr[i];
	
			
		}
int res=-1;
while(l<=h) {
	int m=(l+h)/2;
	if(isPossibleSolu(arr,a,m)==true) {
		res=m;
		h=m-1;
		
		
	}
	else {
		l=m+1;
	}
}
return res*b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,20,30,40};
int a=2;
int b=3;
System.out.println(maxTime(arr,a,b));
	}

}
