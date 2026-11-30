
package com.Arrays;

import java.util.Scanner;

public class TestDemo8 {

    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter the element");
    	int a[] = {3, 6, 7, 4, 2};
        int k =sc.nextInt() ;
        int max = 0;
        for (int i = 0; i <= k; i++) {
        	 max = 0;
        	 for (int j = 0; j < a.length; j++) {

                if (a[j] > max) {
                    max = a[j];
                }
            }

            for (int j = 0; j < a.length; j++) {
                if (a[j] == max) {
                    a[j] = 0;
                    break;
                }
            }
        }

        System.out.println( "largest element: " + max);
    }
}


