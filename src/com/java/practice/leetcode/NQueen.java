package com.java.practice.leetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class NQueen {
    public static int count =0;
    public static void main(String[] args) {
        System.out.println(solveNQueens(4));
    }
    public static List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                board[i][j] = '.';
        List<List<String>> res = new ArrayList<>();
        solve(0, board, res);
//        solve1(0, board);
        return res;
    }

    public static void solve1(int col, char[][] board){
        if (col == board.length) {
            for (char[] chars : board) {
                for (int j = 0; j < board[0].length; j++)
                    System.out.print(chars[j] + ", ");
                System.out.println();
            }
            return;
        }

        for (int row = 0; row < board.length; row++) {
            if (isSafe(row, col, board)) {
                board[row][col] = 'Q';
                solve1(col + 1, board);
                board[row][col] = '.';
            }
        }
    }
    public static void solve(int col, char[][] board, List<List<String>> res){
        if (col == board.length) {
            for (char[] chars : board) {
                for (int j = 0; j < board[0].length; j++)
                    System.out.print(chars[j] + ", ");
                System.out.println();
            }
            res.add(construct(board));
            return;
        }

        for (int row = 0; row < board.length; row++) {
            if (isSafe(row, col, board)) {
                board[row][col] = 'Q';
                solve(col + 1, board, res);
                board[row][col] = '.';
            }
        }
    }
    static List<String> construct(char[][] board) {
        List<String> res = new LinkedList<>();
        for (char[] chars : board) {
            String s = new String(chars);
            res.add(s);
        }
        return res;
    }
    public static boolean isSafe(int row, int col, char[][] board){
        int duprow = row;
        int dupcol = col;
        while (row >= 0 && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row--;
            col--;
        }

        col = dupcol;
        row = duprow;
        while (col >= 0) {
            if (board[row][col] == 'Q') return false;
            col--;
        }

        row = duprow;
        col = dupcol;
        while (col >= 0 && row < board.length) {
            if (board[row][col] == 'Q') return false;
            col--;
            row++;
        }
        return true;
    }
}
