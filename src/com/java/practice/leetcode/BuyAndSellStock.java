package com.java.practice.leetcode;

public class BuyAndSellStock {
    static void main() {
        int [] prices = {7,1,5,3,6,4};
        int [] prices1 = {7,2,5,3,8,1,5};
        System.out.println(maxProfit(prices,0,true));
        System.out.println(maxProfitForSingle(prices1));
    }

    // you can buy and sell in multiple times.
    public static int maxProfit(int [] prices, int index, boolean buy){
        if(index==prices.length) return 0;
        int profit;
        if(buy){
            profit = Math.max(-prices[index]+maxProfit(prices, index+1, false),maxProfit(prices,index+1, true));
        }else{
            profit = Math.max(prices[index]+maxProfit(prices, index+1, true),maxProfit(prices,index+1, false));
        }
        return profit;
    }

    public static int maxProfitForSingle(int [] prices){
        int profit=0;
        int minSoFar=prices[0];
        for (int i=1;i<prices.length;i++){
            minSoFar=Math.min(minSoFar,prices[i]);
            profit=Math.max(profit,prices[i]-minSoFar);
        }
        return profit;
    }
}
