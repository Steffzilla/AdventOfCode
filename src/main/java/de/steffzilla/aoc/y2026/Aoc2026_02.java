package de.steffzilla.aoc.y2026;

import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;

import java.util.List;

public class Aoc2026_02 {

    private static final String DAY = "02";
    private static final String YEAR = "2026";
    public static final String BASEDIR = Utils.inputDir("AoC", YEAR);
    public static final String FILENAME = "input" + YEAR + "_" + DAY + ".txt";
    public static final String PATH = BASEDIR + FILENAME;

    static void main() {
        System.out.println(DAY + ".12." + YEAR);
        List<String> inputLines =
                Utils.getStringList(PATH);

        solve(inputLines);
    }

    static Pair<String, String> solve(List<String> inputLines) {
        return new Pair<>(part1(inputLines), part2(inputLines));
    }

    private static String part1(List<String> inputLines) {
        long count = navigate(inputLines.getFirst());

        System.out.println("\nPart 1 > Result: " + count);
        return String.valueOf(count);
    }

    static long navigate(String program) {
        String waypoints = "roygbv";
        int currentPos = 0;
        long result = 0;
        for (int i = 0; i < program.length(); i++) {
            String instruction = program.substring(i, i + 1);
            int nextPos = waypoints.indexOf(instruction);
            int distance = nextPos - currentPos;
            result += distance > 0 ? distance : distance + waypoints.length();
            currentPos = nextPos;
        }
        return result;
    }

    private static String part2(List<String> inputLines) {
        String program = inputLines.getFirst();
        String rearrangedProgram = sortProgram(program);
        long count = navigate(rearrangedProgram);

        System.out.println("\nPart 2 > Result: " + count);
        return String.valueOf(count);
    }

    static String sortProgram(String program) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Utils.countCharInString(program, 'r'); i++) {
            sb.append("r");
        }
        for (int i = 0; i < Utils.countCharInString(program, 'v'); i++) {
            sb.append("v");
        }
        for (int i = 0; i < Utils.countCharInString(program, 'b'); i++) {
            sb.append("b");
        }
        for (int i = 0; i < Utils.countCharInString(program, 'g'); i++) {
            sb.append("g");
        }
        for (int i = 0; i < Utils.countCharInString(program, 'y'); i++) {
            sb.append("y");
        }
        for (int i = 0; i < Utils.countCharInString(program, 'o'); i++) {
            sb.append("o");
        }

        return sb.toString();
    }

}