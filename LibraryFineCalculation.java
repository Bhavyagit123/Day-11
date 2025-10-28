package com.codegnan.arrays;

import java.util.*;

public class LibraryFineCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of books and number of queries
        int N = scanner.nextInt();
        int Q = scanner.nextInt();

        // Input: daily fines for each book
        int[] fines = new int[N];
        for (int i = 0; i < N; i++) {
            fines[i] = scanner.nextInt();
        }

        // Process each query
        for (int q = 0; q < Q; q++) {
            int L = scanner.nextInt(); // start index (1-based)
            int R = scanner.nextInt(); // end index (1-based)
            int T = scanner.nextInt(); // threshold

            int total = 0;

            // Calculate sum in the given range
            for (int i = L - 1; i < R; i++) {
                total += fines[i];
            }

            // Cap the total fine at threshold if it exceeds T
            if (total > T) {
                total = T;
            }

            // Output result for this query
            System.out.println(total);
        }

        scanner.close();

	}

}
