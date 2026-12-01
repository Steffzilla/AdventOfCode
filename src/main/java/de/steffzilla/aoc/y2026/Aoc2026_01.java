package de.steffzilla.aoc.y2026;

import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Aoc2026_01 {

    private static final String DAY = "01";
    private static final String YEAR = "2026";
    public static final String BASEDIR = Utils.inputDir("AoC", YEAR);
    public static final String FILENAME = "input" + YEAR + "_" + DAY + ".txt";
    public static final String PATH = BASEDIR + FILENAME;

    static final String example = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    static void main() {
        System.out.println(DAY + ".12." + YEAR);
        //List<String> inputLines = example.lines().toList();
        List<String> inputLines = Utils.getStringList(PATH);

        solve(inputLines);
    }

    static Pair<String, String> solve(List<String> inputLines) {
        Stream<Integer> intStream = inputLines.stream().map(Integer::parseInt);
        Map<Integer, Long> map = intStream.collect(
                Collectors.toMap(Function.identity(),
                        (current) -> 1L,
                        Long::sum));
        return new Pair<>(part1(map), part2(map));
    }

    private static String part1(Map<Integer, Long> map) {
        long result = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

        System.out.println("\nPart 1 > Result: " + result);
        return String.valueOf(result);
    }


    private static String part2(Map<Integer, Long> map) {
        long result = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

        System.out.println("\nPart 2 > Result: " + result);
        return String.valueOf(result);
    }

}