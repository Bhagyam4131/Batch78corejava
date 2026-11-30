package com.Arrays;

import java.util.Scanner;

public class TestDemo4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the arr size:");
		int size=sc.nextInt();
		int [] arr=new int[size];
		int positive=0;
		int negative=0;
		System.out.println("Enter the number:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		
			if(arr[i]>0) {
				positive++;
			}else if(arr[i]<0){
				negative++;
			}
		}
		System.out.println("Postive numbers:"+positive);
		System.out.println("Negative numbers:"+negative);
		
	}
}
		//int[] arr= {2,3,7,8,4,-1,-5,-9};
		//int positive=0;
		//int negative=0;
		//for(int i=0;i<arr.length;i++) {
			//if(arr[i]>0) {
				//positive++;
			//}else if(arr[i]<0){
				//negative++;
			//}
		//}
		//System.out.println("Postive numbers:"+positive);
		//System.out.println("Negative numbers:"+negative);

	//}

//}
