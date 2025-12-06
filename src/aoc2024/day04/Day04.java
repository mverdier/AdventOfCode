package aoc2024.day04;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Day04 {

    public static Long process() {
        Date start = new Date();

        List<String> table = input();

        if (table == null) {
            return null;
        }

        Long total = findWords2(table);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day04_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<String> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                input.add(strLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static long findWords(List<String> table) {
        long amount = 0;

        int maxX = table.getFirst().length();
        int maxY = table.size();

        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX ; x++) {
                if (table.get(y).charAt(x) == 'X') {
                    amount += matchingWords(table, x, y, maxX, maxY);
                }
            }
        }

        return amount;
    }

    private static int matchingWords(List<String> table, int x, int y, int maxX, int maxY) {
        int total = 0;

        if (y + 3 < maxY) {
            if (x + 3 < maxX) {
                if (charAt(table, x + 1, y + 1) == 'M' && charAt(table, x + 2, y + 2) == 'A' && charAt(table, x + 3, y + 3) == 'S') {
                    total++;
                }
            }

            if (x - 3 >= 0) {
                if (charAt(table, x - 1, y + 1) == 'M' && charAt(table, x - 2, y + 2) == 'A' && charAt(table, x - 3, y + 3) == 'S') {
                    total++;
                }
            }

            if (charAt(table, x, y + 1) == 'M' && charAt(table, x, y + 2) == 'A' && charAt(table, x, y + 3) == 'S') {
                total++;
            }
        }

        if (y - 3 >= 0) {
            if (x + 3 < maxX) {
                if (charAt(table, x + 1, y - 1) == 'M' && charAt(table, x + 2, y - 2) == 'A' && charAt(table, x + 3, y - 3) == 'S') {
                    total++;
                }
            }

            if (x - 3 >= 0) {
                if (charAt(table, x - 1, y - 1) == 'M' && charAt(table, x - 2, y - 2) == 'A' && charAt(table, x - 3, y - 3) == 'S') {
                    total++;
                }
            }

            if (charAt(table, x, y - 1) == 'M' && charAt(table, x, y - 2) == 'A' && charAt(table, x, y - 3) == 'S') {
                total++;
            }
        }

        if (x + 3 < maxX) {
            if (charAt(table, x + 1, y) == 'M' && charAt(table, x + 2, y) == 'A' && charAt(table, x + 3, y) == 'S') {
                total++;
            }
        }

        if (x - 3 >= 0) {
            if (charAt(table, x - 1, y) == 'M' && charAt(table, x - 2, y) == 'A' && charAt(table, x - 3, y) == 'S') {
                total++;
            }
        }

        return total;
    }

    //==============

    private static long findWords2(List<String> table) {
        long amount = 0;

        int maxX = table.getFirst().length();
        int maxY = table.size();

        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX ; x++) {
                if (table.get(y).charAt(x) == 'A') {
                    amount += matchingWords2(table, x, y, maxX, maxY);
                }
            }
        }

        return amount;
    }

    private static int matchingWords2(List<String> table, int x, int y, int maxX, int maxY) {
        if (y + 1 < maxY && y - 1 >= 0 && x + 1 < maxX && x - 1 >= 0) {
            char tl = charAt(table, x - 1, y - 1);
            char tr = charAt(table, x + 1, y - 1);
            char bl = charAt(table, x - 1, y + 1);
            char br = charAt(table, x + 1, y + 1);
            if ((tl == 'M' && br == 'S' || tl == 'S' && br == 'M')
                && (tr == 'M' && bl == 'S' || tr == 'S' && bl == 'M')) {
                return 1;
            }
        }

        return 0;
    }


    private static char charAt(List<String> table, int x, int y) {
        return table.get(y).charAt(x);
    }
}
