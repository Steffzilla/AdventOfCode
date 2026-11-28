package de.steffzilla.competitive.exercises;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClimbingStairsProblemTest {

    @Test
    void climbStairs() {
        //assertEquals(0, ClimbingStairsProblem.climbStairs(0));
        assertEquals(20365011074L, ClimbingStairsProblem.climbStairs(50));
    }

    @Test
    void climbStairsRecursive() {
        assertEquals(20365011074L, ClimbingStairsProblem.climbStairsRecursive(50));
    }
}