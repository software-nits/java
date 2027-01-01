package com.java.practice.leetcode;

public class GasStation {
    static void main() {
        int[] gas = {1,2,3,4,5};
        int[] cost = {3,4,5,1,2};
        System.out.println(canCompleteCircuit(gas, cost));
    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int currentGas=0;
        int result=0;
        int totalCost=0;
        int totalGas=0;
        for(int i=0;i<gas.length;i++){
            totalCost+=cost[i];
            totalGas+=gas[i];
            currentGas = currentGas-cost[i]+gas[i];

            if(currentGas<0){
                result=i+1;
                currentGas=0;
            }
        }
        return totalCost>totalGas ? -1 : result;
    }
}
