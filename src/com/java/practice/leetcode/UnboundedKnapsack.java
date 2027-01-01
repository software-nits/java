package com.java.practice.leetcode;

public class UnboundedKnapsack {
    static void main() {
        int target = 5;
        int [] value = {15, 14, 10, 45, 30};
        int [] weight = {2, 5, 1, 3, 4};
        int [] dp = new int[target+1];
        for(int wet = 1; wet<target+1;wet++) {
            int max =0;
            for (int val = 0;val<value.length;val++) {
                if(wet>=weight[val]) max = Math.max(max, value[val]+dp[wet-weight[val]]);
            }
            dp[wet]=max;
            EggDroppingProblem.print(dp);
        }
        System.out.println(dp[target]);


        int sum = 6;
        int [] coins = {1,2,3};
        int [] dp1 = new int[sum+1];
        dp1[0]=1;
        for (int coin = 0;coin<coins.length;coin++){    // 0 1 2 3 0 0 0 0 0 0    3
            for (int val = coins[coin];val<dp1.length;val++){
                dp1[val] = dp1[val] + dp1[val-coins[coin]];
                EggDroppingProblem.print(dp1);
            }
            System.out.println();
        }

//        for (int coin = 1;coin<=sum;coin++){    // 0 1 2 3 0 0 0 0 0 0    3
//            int total = 0;                         // 3
//            for (int val = 0;val<coins.length;val++){
//                if(coin>=coins[val]) total = 1+dp1[coin-coins[val]];
//            }
//            dp1[coin]=total;
//        }
        EggDroppingProblem.print(dp1);
        System.out.println();
        System.out.println(dp1[sum]);
    }
    // 0 0 0 0 0 0 0 0 0
    // 3 3 3 1
    // 3 3 2 2
    // 3 3 2 1 1
    // 3 3 1 1 1 1
    // 3 2 2 2 1
    // 3 2 2 1 1 1
    // 3 2 1 1 1 1 1
    // 3 1 1 1 1 1 1 1
    // 2 1 1 1 1 1 1 1 1
    // 1 1 1 1 1 1 1 1 1 1
    // 3 3 3
    // 3 3 2 1
    // 3 3 1 1 1
    // 3 2 2 2
    // 3 2 2 1 1
    // 3 2 1 1 1 1
    // 3 1 1 1 1 1 1
    // 2 2 2 2 1
    // 2 2 2 1 1 1
    // 2 2 1 1 1 1 1
    // 2 1 1 1 1 1 1 1
    // 1 1 1 1 1 1 1 1 1

    // 3 3 1
    // 3 2 2
    // 3 2 1 1
    // 3 1 1 1 1
    // 2 2 2 1
    // 2 2 1 1 1
    // 2 1 1 1 1 1
    // 1 1 1 1 1 1 1

    // 2 2 2 2 1
    // 2 2 2 1 1 1
    // 2 2 1 1 1 1 1
    // 2 1 1 1 1 1 1 1
    // 1 1 1 1 1 1 1 1 1
}
