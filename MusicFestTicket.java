package com.codegnan.arrays;

import java.util.*;

public class MusicFestTicket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of seats (N) and number of rotation queries (Q)
        int N = scanner.nextInt();
        int Q = scanner.nextInt();

        // Input: initial ticket values
        int[] tickets = new int[N];
        for (int i = 0; i < N; i++) {
            tickets[i] = scanner.nextInt();
        }

        // Process each rotation query
        for (int q = 0; q < Q; q++) {
            int L = scanner.nextInt(); // start index (1-based)
            int R = scanner.nextInt(); // end index (1-based)
            int K = scanner.nextInt(); // number of left rotations

            // Convert to 0-based indexing
            int start = L - 1;
            int end = R - 1;

            // Calculate actual rotations (avoid unnecessary full rotations)
            int rangeLength = end - start + 1;
            K = K % rangeLength;

            if (K == 0) continue; // no change needed

            // Create a temporary subarray for the rotation range
            int[] temp = new int[rangeLength];
            for (int i = 0; i < rangeLength; i++) {
                temp[i] = tickets[start + i];
            }

            // Perform left rotation
            for (int i = 0; i < rangeLength; i++) {
                tickets[start + i] = temp[(i + K) % rangeLength];
            }
        }

        // Output final ticket arrangement
        for (int i = 0; i < N; i++) {
            System.out.print(tickets[i] + " ");
        }

        scanner.close();

	}

}
