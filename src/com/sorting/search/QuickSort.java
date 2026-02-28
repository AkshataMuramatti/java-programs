package com.sorting.search;

public class QuickSort {
	public static void quicksort(int[] arr,int low,int high) {
		if(low<high) {
			int pi=partition(arr,low,high);
			quicksort(arr,low,pi-1);
			quicksort(arr,pi+1,high);
		}
	}
	private static int partition(int[] arrr,int low,int high) {
		int pivot=arrr[high];
		int i=low-1;
		for(int j=low;j<high;j++) {
			if(arrr[j]<pivot) {
				i++;
				int temp=arrr[i];
				arrr[i]=arrr[j];
				arrr[j]=temp;
			}
		}
		int temp=arrr[i+1];
		arrr[i+1]=arrr[high];
		arrr[high]=temp;
		return i+1;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]  a= {10,7,8,9,1,5};
		int n=a.length;
		QuickSort obj=new QuickSort();
	obj.quicksort(a,0,a.length-1);
		for(int i=0;i<n;++i) {
			System.out.println(a[i]+" ");
		}

	}

}
