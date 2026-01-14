package com.assignment;
import java.util.Scanner;

	public class Oddcount {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        int n = sc.nextInt();

	        
	        int[] arr = new int[n];

	        
	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int oddCount = 0;

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] % 2 != 0) {
	                oddCount++;
	            }
	        }

	  
	        System.out.println("Odd Count = " + oddCount);

	        sc.close();
	    }
	}
	


