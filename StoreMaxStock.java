package com.codegnan.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class StoreMaxStock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of items and number of queries
        int N = scanner.nextInt();
        int Q = scanner.nextInt();

        // Input: stock levels
        int[] stock = new int[N];
        for (int i = 0; i < N; i++) {
            stock[i] = scanner.nextInt();
        }

        // Process each balancing query
        for (int q = 0; q < Q; q++) {
            int L = scanner.nextInt(); // start index (1-based)
            int R = scanner.nextInt(); // end index (1-based)

            // Convert to 0-based indexing
            int start = L - 1;
            int end = R - 1;

            // Extract subarray for the given range
            int length = end - start + 1;
            int[] subArray = new int[length];
            for (int i = 0; i < length; i++) {
                subArray[i] = stock[start + i];
            }

            // Sort subarray to find median
            Arrays.sort(subArray);

            // For even-length, use lower middle (index = (len - 1) / 2)
            int median = subArray[(length - 1) / 2];

            // Update all values in the range to the median
            for (int i = start; i <= end; i++) {
                stock[i] = median;
            }
        }

        // Output final stock levels
        for (int i = 0; i < N; i++) {
            System.out.print(stock[i] + " ");
        }

        scanner.close();

	}

}
