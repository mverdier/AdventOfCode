package aoc2024.day03;

import util.Pair;

import java.io.*;
import java.util.*;

public class Day03 {

    public static Integer process() {
        Date start = new Date();

        List<Pair<Integer, Integer>> input = input2();

        if (input == null) {
            return null;
        }

        Integer total = processNumbers(input);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<Pair<Integer, Integer>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day03_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Pair<Integer, Integer>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split("mul\\(");

                for (String value : values) {
                    String[] subValues = value.split("\\)");

                    String[] numbers = subValues[0].split(",");

                    try {
                        Integer firstNumber = Integer.valueOf(numbers[0]);
                        Integer secondNumber = Integer.valueOf(numbers[1]);

                        if (firstNumber < 0 || firstNumber > 999 || secondNumber < 0 || secondNumber > 999) {
                            continue;
                        }

                        input.add(new Pair<>(firstNumber, secondNumber));
                    } catch (NumberFormatException e) {
                        //Do nothing, continue
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static int processNumbers(List<Pair<Integer, Integer>> numbers) {
        int amount = 0;

        for (Pair<Integer, Integer> pair : numbers) {
            amount += pair.getLeft() * pair.getRight();
        }

        return amount;
    }

    //===================


    private static List<Pair<Integer, Integer>> input2() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day03_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Pair<Integer, Integer>> input = new ArrayList<>();

        boolean enabled = true;

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split("mul\\(");

                for (String value : values) {

                    if (!enabled) {
                        enabled = isEnabled(value, enabled);
                        continue;
                    }

                    String[] subValues = value.split("\\)");

                    String[] numbers = subValues[0].split(",");

                    try {
                        Integer firstNumber = Integer.valueOf(numbers[0]);
                        Integer secondNumber = Integer.valueOf(numbers[1]);

                        if (firstNumber < 0 || firstNumber > 999 || secondNumber < 0 || secondNumber > 999) {
                            enabled = isEnabled(value, enabled);
                            continue;
                        }

                        input.add(new Pair<>(firstNumber, secondNumber));
                    } catch (NumberFormatException e) {
                        //Do nothing, continue
                    }


                    enabled = isEnabled(value, enabled);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static boolean isEnabled(String value, boolean enabled) {
        if (enabled) {
            if (value.contains("do()") && value.contains("don't()")) {
                if (value.indexOf("do()") < value.indexOf("don't()")) {
                    enabled = false;
                }
            } else if (value.contains("don't()")) {
                enabled = false;
            }
        } else {
            if (value.contains("do()") && value.contains("don't()")) {
                if (value.indexOf("do()") > value.indexOf("don't()")) {
                    enabled = true;
                }
            } else if (value.contains("do()")) {
                enabled = true;
            }
        }
        return enabled;
    }

}
