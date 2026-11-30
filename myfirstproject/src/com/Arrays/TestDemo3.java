package com.Arrays;

import java.util.Scanner;

public class TestDemo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the arr size:");
		int size=sc.nextInt();
		int [] arr=new int[size];
		int even=0;
		int odd=0;
		System.out.println("Enter the number:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]%2==0) {
			even++;
		}else {
			odd++;
		}
		}
	
		System.out.println("even Number:"+ even);
		System.out.println("odd number:"+odd);
	}
}
		
			//int [] num= {2,6,7,8,9};
		//int even=0;
		//int odd=0;
		//for(int i=0;i<num.length;i++) {
			//if(num[i]%2==0) {
				//even++;
				//}else {
				//	odd++;
				//}
		//}
		//System.out.println("even Number:"+ even);
		//System.out.println("odd number:"+odd);

	//}

//}
