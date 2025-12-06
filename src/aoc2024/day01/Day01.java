package aoc2024.day01;

import util.Pair;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Day01 {

    public static Integer process() {
        Date start = new Date();

        List<Pair<Integer, Integer>> input = input();

        if (input == null) {
            return null;
        }

        Integer total = 0;
        for (Pair<Integer, Integer> vals : input) {
            total += processDistance(vals.getLeft(), vals.getRight());
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<Pair<Integer, Integer>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day01_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split(" ");
                left.add(Integer.valueOf(values[0]));
                right.add(Integer.valueOf(values[values.length - 1]));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        Collections.sort(left);
        Collections.sort(right);

        List<Pair<Integer, Integer>> pairs = new ArrayList<>();
        for (int i = 0 ; i < left.size() ; i++) {
            pairs.add(new Pair<>(left.get(i), right.get(i)));
        }

        return pairs;
    }

    private static int processDistance(Integer left, Integer right) {
        if (left == null && right == null) {
            return 0;
        }

        if (left == null) {
            return right;
        }

        if (right == null) {
            return left;
        }

        return Math.abs(left - right);
    }

    //=================

    public static Integer process2() {
        Date start = new Date();

        List<Pair<Integer, Integer>> input = input2();

        if (input == null) {
            return null;
        }

        Integer total = 0;
        for (Pair<Integer, Integer> vals : input) {
            total += vals.getLeft() * vals.getRight();
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<Pair<Integer, Integer>> input2() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day01_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split(" ");
                left.add(Integer.valueOf(values[0]));
                right.add(Integer.valueOf(values[values.length - 1]));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        Collections.sort(left);
        Collections.sort(right);

        List<Pair<Integer, Integer>> pairs = new ArrayList<>();
        for (int i = 0 ; i < left.size() ; i++) {
            pairs.add(new Pair<>(left.get(i), Collections.frequency(right, left.get(i))));
        }

        return pairs;
    }
}
