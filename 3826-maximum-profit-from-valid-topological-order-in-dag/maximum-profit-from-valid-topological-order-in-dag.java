import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        int[] prereq = new int[n];

        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        long[] dp = new long[total];
        Arrays.fill(dp, -1L);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) continue;

                if ((prereq[i] & mask) == prereq[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}