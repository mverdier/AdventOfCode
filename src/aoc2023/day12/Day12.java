package aoc2023.day12;

import java.io.*;
import java.util.*;

public class Day12 {

    public static Long process() {
        Date start = new Date();

        List<Row> rows = input();

        if (rows == null) {
            return null;
        }

        long total = 0L;

        for (Row row : rows) {
            total += arrangementsNaive(row);
        }


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static long arrangementsNaive(Row row) {
        long arrangements = 0L;

        if (! row.getSprings().contains("?")) {
            return 1L;
        }

        List<Index> indexes = new ArrayList<>();
        for (int i = 0; i < row.getSprings().length(); i++) {
            if (row.getSprings().charAt(i) == '?') {
                indexes.add(new Index(i, false));
            }
        }


        boolean done = false;
        for (int i = 0; i < Math.pow(2, indexes.size()); i++) {

            done = true;
            for (Index index : indexes) {
                done = done && index.isState();
            }

            for (int j = 0; j < indexes.size(); j++) {

            }
        }

        return arrangements;
    }

    private static String computeString(String input, List<Index> indexes) {
        String output = input;

        for (Index index : indexes) {
            output = output.substring(0, index.getIndex())
                    + (index.isState() ? '#' : '.')
                    + output.substring(index.getIndex() + 1);
        }

        return output;
    }

    private static long arrangements(Row row) {
        long arrangements = 0L;

        if (! row.getSprings().contains("?")) {
            return 1L;
        }

        List<Character> stringGroups = new ArrayList<>();
        for (int i = 0; i < row.getSprings().length(); i++) {

        }

        return arrangements;
    }

    private static List<Integer> groups(String input) {
        List<Integer> groups = new ArrayList<>();
        Integer count = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (c == '#') {
                count++;
            } else {
                groups.add(count);
                count = 0;
            }
        }

        if (count != 0) {
            groups.add(count);
        }

        return groups;
    }

    private static List<Row> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day12_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }


        List<Row> rows = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] strings = strLine.split(" ");
                Row row = new Row();
                row.setSprings(strings[0]);
                for (String s : strings[1].split(",")) {
                    row.addGroup(Integer.valueOf(s));
                }

                rows.add(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return rows;
    }
}
