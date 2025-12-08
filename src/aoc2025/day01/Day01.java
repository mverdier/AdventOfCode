package aoc2025.day01;

import util.Pair;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Day01 {

    public static Integer process() {
        Date start = new Date();

        List<Pair<Character, Integer>> input = input();

        if (input == null) {
            return null;
        }

        int position = 50;
        int total = 0;
        for (Pair<Character, Integer> vals : input) {
            position = processInput(position, vals);
            if (position == 0) {
                total++;
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    public static Integer process2() {
        Date start = new Date();

        List<Pair<Character, Integer>> input = input();

        if (input == null) {
            return null;
        }

        int position = 50;
        int total = 0;
        Pair<Integer, Integer> result;
        for (Pair<Character, Integer> vals : input) {
            result = processInput2(position, vals);

            position = result.getLeft();
            total += result.getRight();
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<Pair<Character, Integer>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2025/day01/input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
        List<Pair<Character, Integer>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                Character direction = strLine.charAt(0);
                String amountValue = strLine.substring(1);
                Integer amount = Integer.valueOf(amountValue);
                input.add(new Pair<>(direction, amount));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static int processInput(int position, Pair<Character, Integer> vals) {
        if (vals.getLeft() == 'L') {
            position -= vals.getRight();
        } else {
            position += vals.getRight();
        }

        return normalise(position);
    }

    private static int normalise(int position) {

        if (position >= 0 && position < 100) {
            return position;
        }

        if (position < 0) {
            position = 100 + position;
        } else {
            position = position - 100;
        }

        return normalise(position);
    }

    private static Pair<Integer, Integer> processInput2(int position, Pair<Character, Integer> vals) {
        System.out.println(position + " -> " + vals.getLeft() + "" +  vals.getRight());
        int hits = 0;

        if (vals.getLeft() == 'L') {
            if (position == 0) {
                hits -= 1;
            }
            position -= vals.getRight();
            if (position % 100 == 0) {
                hits += 1;
            }
        } else {
            position += vals.getRight();
        }


        var result = normalise2(position);
        System.out.println("Total hits: " + result.getRight());
        return new Pair<>(result.getLeft(), result.getRight() + hits);
    }


    private static Pair<Integer, Integer> normalise2(int position) {
        int hits = 0;

        System.out.println("Position to normalise: " + position);
        if (position >= 0 && position < 100) {
            return new Pair<>(position, 0);
        }

        if (position < 0) {
            position = 100 + position;
        } else {
            position = position - 100;
        }
        hits++;;
        System.out.println("One hit. New position to normalise: " + position);

        var result = normalise2(position);
        return new Pair<>(result.getLeft(), result.getRight() + hits);
    }
}
