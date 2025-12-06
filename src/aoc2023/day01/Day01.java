package aoc2023.day01;

import java.io.*;
import java.util.*;

public class Day01 {

    private static List<String> NUMBERS = Arrays.asList("one", "two", "three", "four", "five", "six", "seven", "eight", "nine");
    private static List<Character> VALUES = Arrays.asList('1', '2', '3', '4', '5', '6', '7', '8', '9');

    public static Integer process() {
        Date start = new Date();

        List<String> codes = codes();

        if (codes == null) {
            return null;
        }

        Integer total = 0;
        for (String code : codes) {
            total += processCode(code);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<String> codes() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day01_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<String> output = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                output.add(strLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return output;
    }

    private static Integer processCode(String code) {

        Character first = null;
        Character last = null;

        for (int i = 0; i < code.length(); i++) {
            char val = code.charAt(i);
            if (Character.isDigit(val)) {
                if (first == null) {
                    first = val;
                }
                last = val;
            } else {
                for (int j = 0; j < NUMBERS.size(); j++) {
                    String number = NUMBERS.get(j);
                    if (code.substring(i).indexOf(number) == 0) {
                        if (first == null) {
                            first = VALUES.get(j);
                        }
                        last = VALUES.get(j);
                    }
                }
            }
        }

        System.out.println("Code: " + code + " / First: " + (first == null ? "null" : first) + " / Last: " + (last == null ? "null" : last));

        if (first == null) {
            System.out.println("Result: 0");
            return 0;
        } else {
            char[] array = {first, last};
            String result = new String(array);
            System.out.println("Result: " + result);
            return Integer.valueOf(result);
        }
    }
}
