package aoc2025.day04;

import util.Coords;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Day04 {

    public static Long process() {
        Date start = new Date();

        List<String> input = input();

        if (input == null) {
            return null;
        }

        Long count = count2(input);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return count;
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2025/day04/input.txt");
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

    private static long count(List<String> input) {
        long count = 0L;
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);

            for (int j = 0; j < line.length(); j++) {

                if (line.charAt(j) == '@' && checkSurrounding(j, i, input, 3)) {
                    count++;
                }
            }
        }

        return count;
    }

    private static boolean checkSurrounding(int x, int y, List<String> input, int max) {
        int countSurrounding = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int yIndex = y + i;
                int xIndex = x + j;
                if (!(j == 0 && i == 0)
                        && yIndex >= 0 && xIndex >= 0
                        && yIndex < input.size() && xIndex < input.getFirst().length()
                        && input.get(yIndex).charAt(xIndex) == '@') {
                    countSurrounding++;
                }
            }
        }

        return countSurrounding <= max;
    }


    private static long count2(List<String> input) {
        List<Coords> toRemove = new ArrayList<>();
        long count = 0L;
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);

            for (int j = 0; j < line.length(); j++) {

                if (line.charAt(j) == '@' && checkSurrounding(j, i, input, 3)) {
                    count++;
                    toRemove.add(new Coords(j, i));
                }
            }
        }

        if (count == 0) {
            return count;
        }

        removePaper(input, toRemove);

        return count + count2(input);
    }

    private static void removePaper(List<String> input, List<Coords> toRemove) {
        for (Coords coords : toRemove) {
            StringBuilder sb = new StringBuilder(input.get(coords.y));
            sb.setCharAt(coords.x, 'X');
            input.set(coords.y, sb.toString());
        }
    }
}