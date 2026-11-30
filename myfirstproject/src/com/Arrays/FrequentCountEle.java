package com.Arrays;

public class FrequentCountEle {

	public static void main(String[] args) {
		int arr[]= {1,2,3,1,2,3,4,5,6,1,4,2};
		for(int i=0;i<arr.length;i++) {
			int count=0;
			boolean found=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					 found=true;
					 break;
				}
				
			}
			if(!found) {
				for(int s=0;s<arr.length;s++) {
					if(arr[s]==arr[i]) {
						count++;
					}
				}
				System.out.println(arr[i] +" --->"+ count);
			}
		}

	}

}
//int arr[]={1,2,4,5,1,2,1,2,};
// boolean[]a=new boolean(arr.length);
// for(int i=0;i<arr.length;i++){
//    int c=0;
//    if(boolean[i]){
//    continue;
//}
//   for(int j=1;j<arr.length;j++){
//    if(arr[i]==arr[j]){
//     c++;
// arr[i]=true;
// }
// s.o.p(arr[i] + " -->"+c)

