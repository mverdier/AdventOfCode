package aoc2023.day03;

import java.io.*;
import java.util.*;

public class Day03 {
    public static Integer process() {
        Date start = new Date();

        List<String> schematic = schematic();

        int total = 0;

        for (int lineNumber = 0; lineNumber < schematic.size(); lineNumber++) {
            String line = schematic.get(lineNumber);

            for (int i = 0; i < line.length(); i++) {
                char character = line.charAt(i);

                if (Character.isDigit(character)) {
                    int numberStartIndex = i;
                    int numberEndIndex = i;

                    boolean fullNumber = false;
                    for (int j = i; j < line.length() && !fullNumber; j++) {
                        char otherChar = line.charAt(j);
                        if (Character.isDigit(otherChar)) {
                            numberEndIndex = j;
                        } else {
                            fullNumber = true;
                            i = j;
                        }
                    }

                    String previousLine = null;
                    if (lineNumber > 0) {
                        previousLine = schematic.get(lineNumber - 1);
                    }

                    String nextLine = null;
                    if (lineNumber <= schematic.size() - 2) {
                        nextLine = schematic.get(lineNumber + 1);
                    }

                    if (isNumberValid(numberStartIndex, numberEndIndex, previousLine, line, nextLine)) {
                        total += Integer.parseInt(line.substring(numberStartIndex, numberEndIndex + 1));
                    }
                }
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static boolean isNumberValid(int numberStartIndex, int numberEndIndex, String previousLine, String currentLine, String nextLine) {

        if (previousLine != null) {
            if (isLineValid(numberStartIndex, numberEndIndex, previousLine)) {
                return true;
            }
        }

        if (nextLine != null) {
            if (isLineValid(numberStartIndex, numberEndIndex, nextLine)) {
                return true;
            }
        }

        if (isLineValid(numberStartIndex, numberEndIndex, currentLine)) {
            return true;
        }

        return false;
    }

    private static boolean isLineValid(int start, int end, String line) {
        String relevant = line.substring(start >= 1 ? start - 1 : start,
                end <= line.length() - 3 ? end + 2 : end + 1);

        String computed = relevant.replaceAll("\\.", "");
        computed = computed.replaceAll("[abc]", "");
        computed = computed.replaceAll("[0-9]", "");

        return !computed.isEmpty();
    }

    private static List<String> schematic() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day03_input.txt");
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




    public static Integer process2() {
        Date start = new Date();

        List<String> schematic = schematic();

        int total = 0;

        for (int lineNumber = 0; lineNumber < schematic.size(); lineNumber++) {
            String line = schematic.get(lineNumber);

            for (int i = 0; i < line.length(); i++) {
                char character = line.charAt(i);

                if (character == '*') {

                    String previousLine = null;
                    if (lineNumber > 0) {
                        previousLine = schematic.get(lineNumber - 1);
                    }

                    String nextLine = null;
                    if (lineNumber <= schematic.size() - 2) {
                        nextLine = schematic.get(lineNumber + 1);
                    }

                    total += getGearRatio(i, previousLine, line, nextLine);
                }
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static int getGearRatio(int gearIndex, String previousLine, String currentLine, String nextLine) {

        System.out.println((previousLine == null ? "" : previousLine + "\n") + currentLine + "\n" + (nextLine == null ? "" : nextLine + "\n"));

        List<Integer> adjacentNumbers = new ArrayList<>();

        if (previousLine != null) {
            adjacentNumbers.addAll(getNumbers(gearIndex, previousLine));
        }

        if (nextLine != null) {
            adjacentNumbers.addAll(getNumbers(gearIndex, nextLine));
        }

        adjacentNumbers.addAll(getNumbers(gearIndex, currentLine));

        if (adjacentNumbers.size() <= 1) {
            return 0;
        }

        int gearRatio = adjacentNumbers.get(0);

        for (int i = 1; i < adjacentNumbers.size(); i++) {
            gearRatio *= adjacentNumbers.get(i);
        }

        return gearRatio;
    }

    private static List<Integer> getNumbers(int gearIndex, String line) {
        int startIndex = gearIndex - 1;
        int endIndex = gearIndex + 1;

        //Left and before
        if (gearIndex == 0) {
            startIndex = 0;
        } else {
            if (Character.isDigit(line.charAt(gearIndex - 1))) {
                for (int i = gearIndex - 1; i > 0; i--) {
                    if (Character.isDigit(line.charAt(i))) {
                        startIndex = i;
                    } else {
                        break;
                    }
                }
            }
        }

        //Right and after
        if (gearIndex >= line.length() - 1) {
            endIndex = gearIndex;
        } else {
            if (Character.isDigit(line.charAt(gearIndex + 1))) {
                for (int i = gearIndex + 1; i < line.length(); i++) {
                    if (Character.isDigit(line.charAt(i))) {
                        endIndex = i;
                    } else {
                        break;
                    }
                }
            }
        }

        String relevantString = line.substring(startIndex, endIndex + 1);

        System.out.println(line);
        System.out.println(relevantString);

        return getValues(relevantString);
    }

    private static List<Integer> getValues(String string) {
        List<Integer> output = new ArrayList<>();

        StringBuilder number = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {
            if (Character.isDigit(string.charAt(i))) {
                number.append(string.charAt(i));
            } else {
                if (!number.isEmpty()) {
                    output.add(Integer.valueOf(number.toString()));
                    number = new StringBuilder();
                }
            }
        }

        if (! number.isEmpty()) {
            output.add(Integer.valueOf(number.toString()));
        }

        for (Integer num : output) {
            System.out.println(num);
        }

        return output;
    }
}
