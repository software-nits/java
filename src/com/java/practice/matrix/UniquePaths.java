package com.java.practice.matrix;

public class UniquePaths {
    static void main() {
        int [][] grid = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        };

        int uniquePaths = findUniquePaths1(0,0,grid);
        System.out.println("Number of unique paths: " + uniquePaths);
        int uniquePaths1 = findUniquePaths(grid);
        System.out.println("Number of unique paths: " + uniquePaths1);
        System.out.println("Number of unique paths with memoization: " + findUniquePathsM(grid));
    }

    private static int findUniquePaths1(int i, int j, int[][] grid) {
        if(i >= grid.length || j >= grid[0].length || grid[i][j] == 1) {
            return 0;
        }
        if(i == grid.length - 1 && j == grid[0].length - 1) {
            return 1;
        }
        return findUniquePaths1(i + 1, j, grid) + findUniquePaths1(i, j + 1, grid);// + findUniquePaths1(i - 1, j, grid) + findUniquePaths1(i, j - 1, grid);
    }

    private static int findUniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        // Initialize the first row and column
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 0;
                } else if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
    private static int findUniquePathsM(int[][] grid) {
        int n = grid[0].length;
        int[] dp = new int[n];
        // Initialize the first row and column
        for (int i = 0; i < grid.length; i++) {
            int[] temp = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) temp[j] = 0;
                else if (i == 0 || j == 0) temp[j] = 1;
                else temp[j] = dp[j] + temp[j - 1];
            }
            dp = temp;
        }
        return dp[n - 1];
    }
}
