package com.Arrays;

public class TestDemo2 {

	public static void main(String[] args) {
		int marks[]= {94,93,96,97,98,99};
		int sum=0;
		int avg=0;
		for(int i=0; i<marks.length;i++) {
			sum=sum+marks[i];
			System.out.println("sum="+sum);
			
		}
		avg=sum/marks.length;
		System.out.println("avg="+avg);
		
		
	

	}

}
