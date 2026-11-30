
package com.Arrays;

public class FCE2 {

    public static void main(String[] args) {

        int arr[] = {1, 2, 4, 5, 1, 2, 1, 2};

        boolean[] a = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {

            if (a[i]) {
                continue;
            }

            int c = 0;

            
            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    c++;
                    a[j] = true;
                }
            }

            System.out.println(arr[i] + " --> " + c);
        }
    }
}
