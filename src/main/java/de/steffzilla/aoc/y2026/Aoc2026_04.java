package de.steffzilla.aoc.y2026;

import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Aoc2026_04 {

    private static final String DAY = "04";
    private static final String YEAR = "2026";
    public static final String BASEDIR = Utils.inputDir("AoC", YEAR);
    public static final String FILENAME = "input" + YEAR + "_" + DAY + ".txt";
    //public static final String FILENAME = "sample"+YEAR+"_"+DAY+".txt";
    public static final String PATH = BASEDIR + FILENAME;

    static final char JOKER = '?';
    static final char[] VALID_LETTERS = {'r', 'o', 'y', 'g', 'b', 'v'};

    static final String examplePart1 = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """;

    static final String examplePart2 = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
            """;

    static void main() {
        System.out.println(DAY + ".12." + YEAR);
        List<String> inputLines = examplePart2.lines().toList();
        //List<String> inputLines = Utils.getStringList(PATH);

        solve(inputLines);
    }

    static Pair<String, String> solve(List<String> inputLines) {
        return new Pair<>(part1(inputLines), part2(inputLines));
    }

    private static String part1(List<String> inputLines) {
        long count = 0;
        HashMap<String, Long> cache = new HashMap<>();
        for (String line : inputLines) {
            if (cache.containsKey(line)) {
                count += cache.get(line);
            } else {
                long numberOfInstructions = calculatePart1Lines(line);
                cache.put(line, numberOfInstructions);
                count += numberOfInstructions;
            }
        }
        System.out.println("\nPart 1 > Result: " + count);
        return String.valueOf(count);
    }

    static long calculatePart1Lines(String line) {
        if (line == null || line.isEmpty()) {
            throw new IllegalStateException("empty line!");
        }
        if (line.chars().allMatch(c -> c == JOKER) || line.chars().filter(c -> c != JOKER).distinct().count() == 1) {
            return 1;
        }
        for (int patternLength = 2; patternLength <= line.length(); patternLength++) {
            boolean found = true;
            for (int i = 0; i < line.length(); i++) {
                if (line.charAt(i) != line.charAt(i % patternLength)) {
                    found = false;
                    break;
                }
            }
            if (found) return patternLength;

            List<char[]> patternToCheck = new ArrayList<>();
            buildPattern(patternToCheck, 0, new char[patternLength]);
            for (char[] pattern : patternToCheck) {
                found = true;
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (c == JOKER) continue;
                    if (c != pattern[i % patternLength]) {
                        found = false;
                        break;
                    }
                }
                if (found) return patternLength;
            }

        }
        throw new IllegalStateException("Should not reach here! Line: " + line);
    }

    private static void buildPattern(List<char[]> patternToCheck, int index, char[] pattern) {
        for (char validLetter : VALID_LETTERS) {
            pattern[index] = validLetter;
            if (index < pattern.length - 1) {
                buildPattern(patternToCheck, index + 1, pattern);
            } else {
                patternToCheck.add(pattern.clone());
            }
        }
    }

    private static String part2(List<String> inputLines) {
        long count = 0;
        StringBuilder sb = new StringBuilder();
        for (String line : inputLines) {
            sb.append(line);
        }

        System.out.println("\nPart 2 > Result: " + count);
        return String.valueOf(count);
    }

}