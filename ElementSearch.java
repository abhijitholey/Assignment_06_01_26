package com.assignment;

import java.util.Scanner;

public class ElementSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        int n = sc.nextInt();

        
        int[] arr = new int[n];

        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        
        int key = sc.nextInt();

        boolean found = false;

        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        
        if (found) {
            System.out.println("Element is present in the array");
        } else {
            System.out.println("Element is not present in the array");
        }

        sc.close();
    }
}
