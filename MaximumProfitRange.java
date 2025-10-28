package com.codegnan.arrays;

import java.util.Scanner;

public class MaximumProfitRange {

	

	    // Function to find maximum subarray sum using Kadane's algorithm
	    public static int kadane(int[] arr, int L, int R) {
	        int maxSum = arr[L];
	        int currentSum = arr[L];

	        for (int i = L + 1; i <= R; i++) {
	            currentSum = Math.max(arr[i], currentSum + arr[i]);
	            maxSum = Math.max(maxSum, currentSum);
	        }

	        return maxSum;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        int n = scanner.nextInt();  // number of days
	        int q = scanner.nextInt();  // number of queries

	        int[] arr = new int[n + 1];  // 1-based indexing

	        for (int i = 1; i <= n; i++) {
	            arr[i] = scanner.nextInt();
	        }

	        while (q-- > 0) {
	            int L = scanner.nextInt();
	            int R = scanner.nextInt();

	            // Apply Kadane's Algorithm within the given range [L, R]
	            int result = kadane(arr, L, R);

	            System.out.println(result);
	        }

	        scanner.close();
	    }
	


	}


