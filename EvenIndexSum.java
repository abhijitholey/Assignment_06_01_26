package com.assignment;

import java.util.Scanner;

public class EvenIndexSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int n = sc.nextInt();

       
        int[] arr = new int[n];

                for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                sum = sum + arr[i];
            }
        }

        
        System.out.println(sum);

        sc.close();
    }
}
