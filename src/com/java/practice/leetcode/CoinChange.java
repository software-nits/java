package com.java.practice.leetcode;

import java.util.Arrays;

public class CoinChange {
    static void main() {
        int [] coins = {186,419,83,408};
        int amount = 6249;
//        int [] coins = {4,5};
//        int amount = 11;

        System.out.println(coinChange(Arrays.stream(coins).sorted().toArray(),amount));
        System.out.println("coinChange----------------------------------------------");
        System.out.println(coinChange1(coins,amount));
    }
    private static int coinChange1(int[] coins, int amount) {
        int[] minCoins = new int[amount+1];
        for(int i=1;i<amount+1;i++){
            minCoins[i]=amount+1;
            for (int coin : coins) if (i >= coin) minCoins[i] = Math.min(minCoins[i], minCoins[i-coin] + 1);
        }
        return minCoins[amount]==amount+1?-1:minCoins[amount];
    }
    private static int coinChange(int[] coins, int amount) {
        int[] previous = new int[amount+1];
        int[] current = new int[amount+1];
        for(int j=1;j<amount+1;j++) previous[j]= j%coins[0]==0?j/coins[0]:amount+1;

        print("previous", coins[0], previous);
        for(int i=1;i<coins.length;i++){
            for(int j=1;j<amount+1;j++){
                if (j >= coins[i] )
                    current[j]=Math.min(previous[j],current[j-coins[i]]+1);
                else current[j]=previous[j];
            }
            print("previous", coins[i-1], previous);
            if (amount >= 0) System.arraycopy(current, 1, previous, 1, amount );
            print("current", coins[i], current);
        }
        return previous[amount]==amount+1?-1:previous[amount];
    }
    private static void print(String name, int coin, int[] array){
        System.out.print(name+": with coin: "+ coin+": ");
        EggDroppingProblem.print(array);
    }
}
