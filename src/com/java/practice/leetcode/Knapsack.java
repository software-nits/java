package com.java.practice.leetcode;

public class Knapsack {
    static void main() {
        int target = 7;
        int [] value = {10, 40, 30, 50};
        int [] weight = {5, 4, 6, 3};

        // with target*2 space
        int [] current = new int[target+1];
        int [] previous = new int[target+1];
        for (int i=0;i<weight.length;i++){
            for (int j=1;j<target+1;j++){
                if(j>=weight[i]) current[j] = Math.max(previous[j], value[i] + previous[j-weight[i]]);
                else current[j] = previous[j];
            }
            previous = current;
            current = new int[target+1];
            EggDroppingProblem.print(previous);
        }
        System.out.println(previous[target]);

        // with target*value.length space
        int [][] matrix = new int[value.length+1][target+1];
        for (int row = 1; row<matrix.length; row++){
            for (int column = 1; column<target+1; column++){
                if(column>=weight[row-1]) matrix[row][column] = Math.max(matrix[row-1][column], value[row-1] + matrix[row-1][column-weight[row-1]]);
                else matrix[row][column] = matrix[row-1][column];
            }
        }
        System.out.println(matrix[value.length][target]);
        for (int [] row: matrix){
            EggDroppingProblem.print(row);
        }
    }
}
