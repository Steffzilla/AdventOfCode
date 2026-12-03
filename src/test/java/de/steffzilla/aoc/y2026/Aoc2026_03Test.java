package de.steffzilla.aoc.y2026;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Aoc2026_03Test {

    static final String DAY = "03";

    @Test
    public void testSolveExample() {
        Pair<String, String> solutions = Aoc2026_03.solve(Aoc2026_03.example3_part1.lines().toList());
        assertEquals("30", solutions.getValue0());
        solutions = Aoc2026_03.solve(Aoc2026_03.example1_part2.lines().toList());
        assertEquals("1", solutions.getValue1());
        solutions = Aoc2026_03.solve(Aoc2026_03.example2_part2.lines().toList());
        assertEquals("196", solutions.getValue1());
    }

    @Test
    public void testSolvePuzzle() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("solutionsAoC.json");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(inputStream);

        Pair<String, String> solutions = Aoc2026_03.solve(Utils.getStringList(Aoc2026_03.PATH));
        assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part1").asText(), solutions.getValue0());
        assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part2").asText(), solutions.getValue1());
    }

}
