package de.steffzilla.competitive.exercises;

import java.util.ArrayList;
import java.util.Arrays;

public class ClimbingStairsProblem {

    public static long climbStairs(int n) {
        ArrayList<Long> steps = new ArrayList<>();
        steps.add(1L);
        for (int i = 1; i <= n; i++) {
            long newSteps = 0;
            if (i > 0) {
                newSteps += steps.get(i - 1);
            }
            if (i > 1) {
                newSteps += steps.get(i - 2);
            }
            steps.add(newSteps);
        }
        System.out.println(steps.get(n));
        return steps.get(n);
    }

    public static long climbStairsRecursive(int n) {
        long[] array = new long[n + 1];
        Arrays.fill(array, -1L);
        return climbStairsRecursive(n, array);
    }

    private static long climbStairsRecursive(int n, long[] cache) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (cache[n] != -1) {
            return cache[n];
        }
        return cache[n] = climbStairsRecursive(n - 1, cache) + climbStairsRecursive(n - 2, cache);
    }

}
