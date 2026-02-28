package com.array;

public class WoodCutting {
static int findwoodcount(int[] highth,int mid) {
		int wc=0;
		for(int i=0;i<highth.length;i++) {
			if(highth[i]>mid) {
			  	wc=wc+(highth[i]-mid);
			}
		}
		return wc;
	}
	
	static int machinehight(int[] h,int b) {
	int max=0;
	for(int i=0;i<h.length;i++) {
		if(h[i]>max) {
			max=h[i];
		}
	}
	int low=0,highth=max,mid=0;
	while(low<highth) {
		mid=(low+highth)/2;
		
		int wc=findwoodcount(h,mid);
		if(wc==b ||low==mid) {
			return mid;
		}
			else if(wc>b) {
				low=mid;
			}
			else {
				highth=mid;
				
			}
		}
	return -1;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {20,15,10,17};
		int b=7;
		System.out.println(machinehight(arr,b));
		

	}

}
