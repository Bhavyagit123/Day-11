package com.codegnan.arrays;

import java.util.*;

public class WaterUsageSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of stations (N) and number of queries (Q)
        int N = scanner.nextInt();
        int Q = scanner.nextInt();

        // Input: initial water usage array
        int[] usage = new int[N];
        for (int i = 0; i < N; i++) {
            usage[i] = scanner.nextInt();
        }

        // Process each query
        for (int q = 0; q < Q; q++) {
            int L = scanner.nextInt();
            int R = scanner.nextInt();
            int X = scanner.nextInt();

            // Apply adjustment from L to R (1-based index)
            for (int i = L - 1; i < R; i++) {
                usage[i] += X;

                // Ensure no negative usage
                if (usage[i] < 0) {
                    usage[i] = 0;
                }
            }
        }

        // Output the final water usage
        for (int i = 0; i < N; i++) {
            System.out.print(usage[i] + " ");
        }

}




	}


