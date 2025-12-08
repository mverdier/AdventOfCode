package aoc2025.day02;

import util.Pair;

import java.io.*;
import java.util.*;

public class Day02 {

    public static Long process() {
        Date start = new Date();

        List<Pair<Long, Long>> input = input();

        if (input == null) {
            return null;
        }

        List<Long> invalidIds = new ArrayList<>();
        for (Pair<Long, Long> range : input) {
            invalidIds.addAll(processRange2(range));
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));


        return countTotal(invalidIds);
    }

    private static List<Pair<Long, Long>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2025/day02/input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Pair<Long, Long>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split(",");

                for (String val : values) {
                    String[] numbers = val.split("-");
                    input.add(new Pair<>(Long.valueOf(numbers[0]), Long.valueOf(numbers[1])));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static List<Long> processRange(Pair<Long, Long> range) {
        List<Long> invalidIds = new ArrayList<>();

        for (long i = range.getLeft(); i <= range.getRight(); i++) {
            String val = String.valueOf(i);
            if (val.length() % 2 == 0) {
                String firstHalf = val.substring(0, val.length() / 2);
                String secondHalf = val.substring(val.length() / 2);

                if (firstHalf.equals(secondHalf)) {
                    invalidIds.add(i);
                }
            }
        }

        return invalidIds;
    }

    private static List<Long> processRange2(Pair<Long, Long> range) {
        List<Long> invalidIds = new ArrayList<>();

        for (long i = range.getLeft(); i <= range.getRight(); i++) {
            boolean added = false;
            String val = String.valueOf(i);

            for (int j = 1; j <= val.length() - 1 && !added; j++) {

                if (val.length() % j == 0) {
                    List<String> chunks = new ArrayList<>((val.length() + j - 1) / j);

                    for (int start = 0; start < val.length(); start += j) {
                        chunks.add(val.substring(start, Math.min(val.length(), start + j)));
                    }

                    boolean equal = true;
                    for (int k = 0; k < chunks.size(); k++) {
                        if (!chunks.getFirst().equals(chunks.get(k))) {
                            equal = false;
                        }
                    }
                    if (equal) {
                        invalidIds.add(i);
                        added = true;
                    }
                }
            }
        }

        return invalidIds;
    }

    private static long countTotal(List<Long> invalidIds) {
        long total = 0;

        for (Long val : invalidIds) {
            total += val;
        }

        return total;
    }
}