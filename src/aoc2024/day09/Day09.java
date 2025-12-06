package aoc2024.day09;

import util.Pair;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Day09 {

    public static Long process() {
        Date start = new Date();


        Long total = 0L;
        List<Pair<Long, List<Integer>>> input = input();

        for (Pair<Long, List<Integer>> row : input) {
            total += process(row, 0, 0L);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()) + " ms");

        return total;
    }

    private static List<Pair<Long, List<Integer>>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day09_input_ex.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Pair<Long, List<Integer>>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        int j = 0;
        try {
            while ((strLine = reader.readLine()) != null) {

            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static Long process(Pair<Long, List<Integer>> row, int startIndex, Long startTotal) {
        return 0L;
    }
}
