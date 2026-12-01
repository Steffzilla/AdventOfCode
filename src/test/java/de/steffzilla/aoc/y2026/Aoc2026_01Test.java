package de.steffzilla.aoc.y2026;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Aoc2026_01Test {

    static final String DAY = "01";

    @Test
    public void testSolveExample() {
        Pair<String, String> solutions = Aoc2026_01.solve(Aoc2026_01.example.lines().toList());
        assertEquals("186276", solutions.getValue0());
        assertEquals("193050", solutions.getValue1());
    }

    @Test
    public void testSolvePuzzle() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("solutionsAoC.json");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(inputStream);

        Pair<String, String> solutions = Aoc2026_01.solve(Utils.getStringList(Aoc2026_01.PATH));
        assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part1").asText(), solutions.getValue0());
        assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part2").asText(), solutions.getValue1());
    }

}
