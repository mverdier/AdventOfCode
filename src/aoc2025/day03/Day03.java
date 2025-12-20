package aoc2025.day03;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Day03 {

    public static Long process() {
        Date start = new Date();

        List<String> input = input();

        if (input == null) {
            return null;
        }

        List<Long> joltages = new ArrayList<>();
        for (String line : input) {
            joltages.add(processJoltage2(line));
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));


        return countTotal(joltages);
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2025/day03/input.txt");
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

    private static Long processJoltage(String line) {
        char first = line.charAt(0);
        Character second = null;

        for (int i = 1; i < line.length(); i++) {
            char current = line.charAt(i);

             if (i == line.length() - 1) {
                 if (second == null || second < current) {
                     second = current;
                 }
             } else if (current > first) {
                first = current;
                second = null;
             } else if (second == null || current > second) {
                 second = current;
             }
        }

        return Long.valueOf(first + "" + second);
    }

    private static Long countTotal(List<Long> joltages) {
        Long total = 0L;

        for (Long joltage : joltages) {
            total += joltage;
        }

        return total;
    }

    private static Long processJoltage2(String line) {
        Integer previousIndex = null;
        List<Character> result = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            boolean done = false;
            int start = previousIndex == null ? 0 : previousIndex + 1;
            int tempIndex = start;
            char tempValue = 0;
            for (int j = start; j < line.length() - (12 - (i + 1)) && !done; j++) {
                char value = line.charAt(j);
                if (value == '9') {
                    tempValue = value;
                    tempIndex = j;
                    done = true;
                } else if (value > tempValue) {
                    tempValue = value;
                    tempIndex = j;
                }
            }

            result.add(i, tempValue);
            previousIndex = tempIndex;
        }

        return makeNumber(result);
    }

    private static Long makeNumber(List<Character> values) {
        StringBuilder number = new StringBuilder();

        for (Character val : values) {
            number.append(val);
        }

        return Long.valueOf(number.toString());
    }
}