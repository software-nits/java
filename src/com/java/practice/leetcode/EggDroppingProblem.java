package com.java.practice.leetcode;

public class EggDroppingProblem {
    static void main() {
        int egg = 9;
        int floor = 100;
        eggDropProblemM(egg, floor);
        eggDropProblem(egg, floor);
        System.out.println("----------------------------------------------");
        eggDropProblemOptimization(egg, floor);
    }

    // not working correctly.
    public static void eggDropProblemM(int egg, int floor){
        int [] previous = new int[floor+1];
        int [] current = new int[floor+1];
        for (int i=1;i<egg+1;i++){
            for (int j=1;j<floor+1;j++){
                if (i==1) current[j]=j;
                else if (j==1) current[j]=1;
                else {
//                    int min = Integer.MAX_VALUE;
//                    for (int k = j-1, l = 0;k>=0;k--,l++) min = Math.min(min, Math.max(current[k],previous[l]));
                    int index = j/2;
                    if(j%2==0){
                        current[j] = Math.min(Math.max(current[index],previous[index-1]),Math.max(current[index-1],previous[index]))+1;
                    }else current[j] = Math.min(current[index],previous[index])+1;
                }
            }
            print(previous);
            previous = current;
            current = new int[floor+1];
        }
        print(previous);
        System.out.println(previous[floor]);
    }

    /**
     * Solves the Egg Dropping Problem using a dynamic programming approach with a 1D array optimization.
     * This method calculates the minimum number of attempts needed to find the critical floor
     * from which an egg will break when dropped.
     *
     * @param egg   The number of eggs available.
     * @param floor The number of floors to test.
     */
    public static void eggDropProblemOptimization(int egg, int floor){
        int [] previous = new int[floor+1];
        int [] current = new int[floor+1];
        for (int i=1;i<egg+1;i++){
            for (int j=1;j<floor+1;j++){
                if (i==1) current[j]=j;
                else if (j==1) current[j]=1;
                else {
                    int min = Integer.MAX_VALUE;
                    for (int k = j-1, l = 0;k>=0;k--,l++) min = Math.min(min, Math.max(current[k],previous[l]));
                    current[j] = ++min;
                }
            }
            print(previous);
            previous = current;
            current = new int[floor+1];
        }
        print(previous);
        System.out.println(previous[floor]);
    }
    public static void eggDropProblem(int egg, int floor){
        int [][] dp = new int[egg+1][floor+1];
        for (int i=1;i<egg+1;i++){
            for (int j=1;j<floor+1;j++){
                if (i==1) dp[i][j]=j;
                else if (j==1) dp[i][j]=1;
                else {
                    int min = Integer.MAX_VALUE;
                    for (int k = j-1, l = 0;k>=0;k--,l++){
                        min = Math.min(min, Math.max(dp[i][k],dp[i-1][l]));
                    }
                    dp[i][j] = min+1;
                }
            }
        }
        for (int [] row: dp) print(row);
        System.out.println(dp[egg][floor]);
    }

    public static void print(int [] array){
        for (int column: array) System.out.print(column+", ");
        System.out.println();
    }




}

/**
 *    egg
 *    \ / floor ->
 *     |  0  1  2  3  4  5  6  7  8  9  10  11  12
 *     0  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0,  0
 *     1  0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12
 *     2  0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4,  5,  5
 *     3  0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4,  4,  4



*                                               ---------------------------min---------------------------               min of all max for each floor
*                                             /               /             |            \                \             for egg break and not break.
*                                            /               /              |             \                \
*                                           /               /               |              \                \
*                                          /               /                |               \                \
*                                       max1             max1             max1             max1             max1        max of each floor for egg break and not break.
*                                     /     \          /     \          /     \          /     \          /     \
*                                    /       \        /       \        /       \        /       \        /       \      (egg, floor) count for each floor after
*                                  (2,0)    (3,4) | (2,1)    (3,3) | (2,2)    (3,2) | (2,3)    (3,1) | (2,4)    (3,0)   egg drop in case of break or not break.

*                                        (1)              (2)              (3)              (4)              (5)        floor number
*                                                                         (3,5)                                         (egg, floor)
*/





