package com.yurii.pavlenko;

/**
 * PasswordFinder: Search for a numeric pair with a specific sum.
 * Demonstrates nested loops and early exit using the return statement.
 */
public class PasswordFinder {
    public static void main(String[] args) {
        // Outer loop iterates i from 1 to 10
        for (int i = 1; i <= 10; i++) {
            // Inner loop iterates j from 1 to 10
            for (int j = 1; j <= 10; j++) {
                // Check if the sum of i and j equals the target (13)
                if (i + j == 13) {
                    // Output the result when the first pair is found
                    System.out.println("Password found: i=" + i + ", j=" + j);

                    // Immediately terminate both loops and the method
                    return;
                }
            }
        }
    }
}