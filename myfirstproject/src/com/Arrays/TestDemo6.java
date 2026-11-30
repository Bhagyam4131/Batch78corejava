package com.Arrays;

public class TestDemo6 {

	public static void main(String[] args) {
		int a[]= {11,12,13,14,15,16};
		for(int i=0;i<a.length;i++) {
			int n=a[i];//[]
			int rev=0;
			while(n>0) {
				int r=n%10; //11 12%10=2
				rev=rev*10+r;// 12*10+2=120
				n=n/10; //12/10=1
			}
			a[i]=rev;
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+ " ");
		}
		
	}

}
