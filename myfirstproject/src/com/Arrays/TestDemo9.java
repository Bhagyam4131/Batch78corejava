package com.Arrays;
import java.util.Scanner;
public class TestDemo9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[] = {1, 9, 7, 2, 1, 0};
		int m = 0;
        int b = 0;
        int s= 0;
        for (int i = 0; i < arr.length; i++) {
        	for (int j = i + 1; j < arr.length; j++) {
        		int profit = arr[j] - arr[i];
        		if (profit > m) {
                    m = profit;
                    b = i;
                    s = j;
                }
            }
        }

        System.out.println("Buy day: " + b);
        System.out.println("Sell day: " + s);
        System.out.println("Maximum profit: " + m);
    }
}
