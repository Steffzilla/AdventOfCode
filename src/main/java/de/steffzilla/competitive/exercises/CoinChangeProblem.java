package de.steffzilla.competitive.exercises;

import java.util.Arrays;

public class CoinChangeProblem {

    static final long INVALID = -1L;
    private static final long UNVISITED = -2L;

    public static long solve(int amount, int[] coins) {
        if (coins == null || amount < 0) {
            return INVALID;
        }
        if (amount == 0) {
            return 0L;
        }
        long[] cache = new long[amount + 1];
        Arrays.fill(cache, UNVISITED);
        cache[0] = 0;
        for (int i = 1; i <= amount; i++) {
            long min = Long.MAX_VALUE;
            for(int coin : coins) {
                long tmp;
                if (i - coin >= 0) {
                    tmp = cache[i - coin];
                    if (tmp != INVALID && tmp < min) min = tmp;
                }
            }
            cache[i] = (min == Long.MAX_VALUE) ? INVALID : min + 1;
        }
        return cache[amount];
    }

    public static long solveRecursive(int amount, int[] coins) {
        if (amount < 0) return INVALID;
        long[] cache = new long[amount + 1];
        Arrays.fill(cache, UNVISITED);
        return solveRecursive(amount, coins, cache);
    }

    private static long solveRecursive(int amount, int[] coins, long[] cache) {
        if (amount == 0) return 0;
        if (cache[amount] != UNVISITED) {
            return cache[amount];
        }
        long min = Long.MAX_VALUE;
        long temp;
        for (int coin : coins) {
            if (amount - coin >= 0) {
                temp = solveRecursive(amount - coin, coins, cache);
                if (temp != INVALID && temp < min) min = temp;
            }
        }
        cache[amount] = (min == Long.MAX_VALUE) ? INVALID : min + 1;
        return cache[amount];
    }

}
