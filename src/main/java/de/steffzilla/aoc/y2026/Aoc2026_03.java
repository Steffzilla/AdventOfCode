package de.steffzilla.aoc.y2026;

import de.steffzilla.competitive.Utils;
import de.steffzilla.competitive.Pair;
import de.steffzilla.competitive.Position;


import java.util.HashSet;
import java.util.List;

public class Aoc2026_03 {

    private static final String DAY = "03";
    private static final String YEAR = "2026";
    public static final String BASEDIR = Utils.inputDir("AoC", YEAR);
    public static final String FILENAME = "input" + YEAR + "_" + DAY + ".txt";
    //public static final String FILENAME = "sample"+YEAR+"_"+DAY+".txt";
    public static final String PATH = BASEDIR + FILENAME;

    static final String example = """
            #...#
            .....
            .....
            .....
            #...#
            """;

    static final String example2 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """;

    static final String example3_part1 = """
            #####
            #####
            #####
            #####
            #####
            """;

    static final String example1_part2 = """
            .#...
            ....#
            .....
            #....
            ...#.
            """;

    static void main() {
        System.out.println(DAY + ".12." + YEAR);
        List<String> inputLines = example1_part2.lines().toList();
        //List<String> inputLines =
        Utils.getStringList(PATH);

        solve(inputLines);
    }

    static Pair<String, String> solve(List<String> inputLines) {
        return new Pair<>(part1(inputLines), part2(inputLines));
    }

    private static String part1(List<String> inputLines) {
        long result = 0;
        int fieldSize = inputLines.size();
        int y = 0;
        HashSet<Position> trees = new HashSet<>();
        for (String line : inputLines) {
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    trees.add(new Position(x, y));
                }
            }
            y++;
        }

        for (Position treePos : trees) {
            long maxSideLength = Math.min(fieldSize - treePos.x(), fieldSize - treePos.y());
            if (maxSideLength < 0 || maxSideLength > fieldSize) {
                throw new IllegalStateException("Wrong maxSideLength: " + maxSideLength);
            }
            for (long sideLength = 1; sideLength < maxSideLength; sideLength++) {
                if (isSquarePart1(treePos, sideLength, trees)) {
                    result++;
                }
            }
        }

        System.out.println("\nPart 1 > Result: " + result);
        return String.valueOf(result);
    }


    private static String part2(List<String> inputLines) {
        long result = 0;
        int fieldSize = inputLines.size();
        int y = 0;
        HashSet<Position> trees = new HashSet<>();
        for (String line : inputLines) {
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    trees.add(new Position(x, y));
                }
            }
            y++;
        }

        for (Position treePos : trees) {
            long maxSideLength = Math.min(fieldSize - treePos.x(), fieldSize - treePos.y());
            if (maxSideLength < 0 || maxSideLength > fieldSize) {
                throw new IllegalStateException("Wrong maxSideLength: " + maxSideLength);
            }
            for (long sideLength = 1; sideLength < maxSideLength; sideLength++) {
                if (isSquarePart1(treePos, sideLength, trees)) {
                    result++;
                }
                for (long sideLengthPart1 = 1; sideLengthPart1 < sideLength; sideLengthPart1++) {
                    long sideLengthPart2 = sideLength - sideLengthPart1;
                    if (sideLengthPart1 + sideLengthPart2 != sideLength) {
                        throw new IllegalStateException("Wrong side length: " + (sideLengthPart1 + sideLengthPart2) + " instead of " + sideLength);
                    }
                    //Position two = new Position(treePos.x() + sideLength, treePos.y());
                    //Position three = new Position(treePos.x(), treePos.y() + sideLength);
                    //Position four = new Position(treePos.x() + sideLength, treePos.y() + sideLength);
                    Position two = new Position(treePos.x() + sideLengthPart1 + sideLengthPart2 + sideLength, treePos.y() + sideLengthPart1);
                    Position three = new Position(treePos.x(), treePos.y() + sideLength);
                    Position four = new Position(treePos.x() + sideLength, treePos.y() + sideLength);
                    if (trees.contains(two) && trees.contains(three) && trees.contains(four)) {
                        result++;
                    }
                }
            }
        }
        System.out.println("\nPart 2 > Result: " + result);
        return String.valueOf(result);
    }

    private static boolean isSquarePart1(Position treePos, long sideLength, HashSet<Position> trees) {
        Position two = new Position(treePos.x() + sideLength, treePos.y());
        Position three = new Position(treePos.x(), treePos.y() + sideLength);
        Position four = new Position(treePos.x() + sideLength, treePos.y() + sideLength);
        if (trees.contains(two) && trees.contains(three) && trees.contains(four)) {
            return true;
        }
        return false;
    }

}