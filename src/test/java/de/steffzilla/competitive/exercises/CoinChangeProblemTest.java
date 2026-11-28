package de.steffzilla.competitive.exercises;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoinChangeProblemTest {

    @Test
    void shouldReturnMinimumCoinsForStandardDenominations() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(0, CoinChangeProblem.solveRecursive(0, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(1, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(2, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(3, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(4, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(5, coins));
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
        assertEquals(3, CoinChangeProblem.solveRecursive(11, coins));
    }

    @Test
    void shouldHandleNonGreedyCoinSets() {
        int[] coins = new int[]{1, 3, 4};
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
    }

    @Test
    void shouldHandleUnsortedCoins() {
        int[] coins = new int[]{5, 1, 2};
        assertEquals(2, CoinChangeProblem.solveRecursive(6, coins));
    }

    @Test
    void shouldReturnInvalidForUnreachableAmounts() {
        int[] coins = new int[]{2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(1, coins));
        assertEquals(1, CoinChangeProblem.solveRecursive(2, coins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(3, coins));
    }

    @Test
    void shouldReturnInvalidForNegativeAmount() {
        int[] coins = new int[]{1, 2, 5};
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(-1, coins));
    }

    @Test
    void shouldHandleEmptyCoinsArray() {
        int[] noCoins = new int[]{};
        assertEquals(0, CoinChangeProblem.solveRecursive(0, noCoins));
        assertEquals(CoinChangeProblem.INVALID, CoinChangeProblem.solveRecursive(42, noCoins));
    }

}