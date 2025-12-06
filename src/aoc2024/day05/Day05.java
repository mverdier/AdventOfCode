package aoc2024.day05;

import java.io.*;
import java.util.*;

public class Day05 {

    public static Integer process() {
        Date start = new Date();

        List<List<Integer>> input = input();

        Map<Integer, List<Integer>> rules = getRules();

        Integer total = 0;

        for (List<Integer> line : input) {
            total += checkIncorrectRules(line, rules);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<List<Integer>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day05_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<List<Integer>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        boolean inputTime = false;
        try {
            while ((strLine = reader.readLine()) != null) {
                if (strLine.isEmpty()) {
                    inputTime = true;
                    continue;
                }
                if (!inputTime) {
                    continue;
                }

                String[] values = strLine.split(",");
                List<Integer> inputLine = new ArrayList<>();
                for (String val : values) {
                    inputLine.add(Integer.valueOf(val));
                }
                input.add(inputLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static Map<Integer, List<Integer>> getRules() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day05_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        Map<Integer, List<Integer>> rules = new HashMap<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                if (strLine.isEmpty()) {
                    return rules;
                }

                String[] ruleDigits = strLine.split("\\|");

                Integer key = Integer.valueOf(ruleDigits[0]);

                List<Integer> value = rules.get(key);
                if (value == null) {
                    value = new ArrayList<>();
                }

                value.add(Integer.valueOf(ruleDigits[1]));

                rules.put(key, value);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return rules;
    }

    private static int checkRules(List<Integer> line, Map<Integer, List<Integer>> rules) {

        for (int i = 0; i < line.size(); i++) {
            Integer numberI = line.get(i);

            for (int j = i + 1; j < line.size(); j++) {
                List<Integer> numberRules = rules.get(line.get(j));

                if (numberRules != null && numberRules.contains(numberI)) {
                    return 0;
                }
            }
        }

        return line.get(line.size() / 2);
    }


    private static int checkIncorrectRules(List<Integer> line, Map<Integer, List<Integer>> rules) {

        for (int i = 0; i < line.size(); i++) {
            Integer numberI = line.get(i);

            for (int j = i + 1; j < line.size(); j++) {
                List<Integer> numberRules = rules.get(line.get(j));

                if (numberRules != null && numberRules.contains(numberI)) {
                    return orderLine(line, rules);
                }
            }
        }

        return 0;
    }

    private static int orderLine(List<Integer> line, Map<Integer, List<Integer>> rules) {
        for (int i = 0; i < line.size(); i++) {
            Integer numberI = line.get(i);

            for (int j = i + 1; j < line.size(); j++) {
                List<Integer> numberRules = rules.get(line.get(j));

                if (numberRules != null && numberRules.contains(numberI)) {
                    List<Integer> copy = new ArrayList<>(line);

                    copy.set(i, line.get(j));
                    copy.set(j, numberI);

                    return orderLine(copy, rules);
                }
            }
        }

        return line.get(line.size() / 2);
    }
}
