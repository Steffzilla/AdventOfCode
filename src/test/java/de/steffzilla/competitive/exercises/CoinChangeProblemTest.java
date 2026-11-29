package de.steffzilla.competitive.exercises;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoinChangeProblemTest {

    @Test
    void shouldReturnMinimumCoinsForStandardDenominations() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(0, CoinChangeProblem.solve(0, coins));
        assertEquals(1, CoinChangeProblem.solve(1, coins));
        assertEquals(1, CoinChangeProblem.solve(2, coins));
        assertEquals(2, CoinChangeProblem.solve(3, coins));
        assertEquals(2, CoinChangeProblem.solve(4, coins));
        assertEquals(1, CoinChangeProblem.solve(5, coins));
        assertEquals(2, CoinChangeProblem.solve(6, coins));
        assertEquals(3, CoinChangeProblem.solve(11, coins));
        assertEquals(2001, CoinChangeProblem.solve(10001, coins));
    }

    @Test
    void shouldRecursiveReturnMinimumCoinsForStandardDenominations() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(0, CoinChangeProblem.solveRecursive(0, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(1, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(2, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(3, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(4, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(5, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
        assertEquals(3, CoinChangeProblem.solveRecursive(11, coins));
        //assertEquals(2001, CoinChangeProblem.solveRecursive(10001, coins)); // StackOverFlow
    }

    @Test
    void shouldHandleNonGreedyCoinSets() {
        int[] coins = new int[]{1, 3, 4};
        assertEquals(2, CoinChangeProblem.solve(6, coins));
    }

    @Test
    void shouldRecursiveHandleNonGreedyCoinSets() {
        int[] coins = new int[]{1, 3, 4};
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
    }

    @Test
    void shouldHandleUnsortedCoins() {
        int[] coins = new int[]{5, 1, 2};
        assertEquals(2, CoinChangeProblem.solve(6, coins));
    }

    @Test
    void shouldRecursiveHandleUnsortedCoins() {
        int[] coins = new int[]{5, 1, 2};
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
    }

    @Test
    void shouldReturnInvalidForUnreachableAmounts() {
        int[] coins = new int[]{2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solve(1, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(2, coins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solve(3, coins));
    }

    @Test
    void shouldRecursiveReturnInvalidForUnreachableAmounts() {
        int[] coins = new int[]{2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(1, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(2, coins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(3, coins));
    }

    @Test
    void shouldReturnInvalidForNegativeAmount() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solve(-1, coins));
    }

    @Test
    void shouldRecursiveReturnInvalidForNegativeAmount() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(-1, coins));
    }

    @Test
    void shouldHandleEmptyCoinsArray() {
        int[] noCoins = new int[]{};
        assertEquals(0, CoinChangeProblem.solve(0, noCoins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solve(42, noCoins));
    }

    @Test
    void shouldRecursiveHandleEmptyCoinsArray() {
        int[] noCoins = new int[]{};
        assertEquals(0, CoinChangeProblem.solveRecursive(0, noCoins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(42, noCoins));
    }

}