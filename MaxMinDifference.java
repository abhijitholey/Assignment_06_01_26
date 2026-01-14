package com.assignment;

import java.util.Scanner;

public class MaxMinDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int n = sc.nextInt();

        
        int[] arr = new int[n];

        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        
        int max = arr[0];
        int min = arr[0];

        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        
        int difference = max - min;
        System.out.println(difference);

        sc.close();
    }
}
