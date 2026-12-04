package de.steffzilla.aoc.y2026;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Aoc2026_04Test {

    static final String DAY = "04";

    @Test
    public void testCalculatePart1Lines() {
        assertEquals(1L, Aoc2026_04.calculatePart1Lines("???"));
        assertEquals(1L, Aoc2026_04.calculatePart1Lines("rrr"));
        assertEquals(1L, Aoc2026_04.calculatePart1Lines("??b?????"));
        assertEquals(3L, Aoc2026_04.calculatePart1Lines("rgbrgbrgbr"));
        assertEquals(2L, Aoc2026_04.calculatePart1Lines("?rv"));
        assertEquals(4L, Aoc2026_04.calculatePart1Lines("b?ry"));
    }

    @Test
    public void testSolveExample() {
        Pair<String, String> solutions = Aoc2026_04.solve(Aoc2026_04.examplePart1.lines().toList());
        assertEquals("16", solutions.getValue0());
        //assertEquals("x", solutions.getValue1());
    }

    @Test
    public void testSolvePuzzle() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("solutionsAoC.json");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(inputStream);

        Pair<String, String> solutions = Aoc2026_04.solve(Utils.getStringList(Aoc2026_04.PATH));
        assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part1").asText(), solutions.getValue0());
        //assertEquals(root.at("/adventOfCode/2026/day" + DAY + "/part2").asText(), solutions.getValue1());
    }

}
