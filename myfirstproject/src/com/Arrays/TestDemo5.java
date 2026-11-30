package com.Arrays;

public class TestDemo5 {

	public static void main(String[] args) {
		int [] arr= {1,0,6,0,9,0,5};
		int n=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int t=arr[i];
				arr[i]=arr[n];
				arr[n]=t;
				n++;
			}
		}
		for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]+" ");
		}
	}
}
				
			//for(int j=i+1;j<arr.length;j++) {
				//if(arr[i]==0) {
				//int t=arr[i];
				//arr[i]=arr[j];
				//arr[j]=t;
				//}
			//}
	//}
		//for(int i=0;i<arr.length;i++) {
			//System.out.println(arr[i]+" ");
		//}
		

	//}

//}
