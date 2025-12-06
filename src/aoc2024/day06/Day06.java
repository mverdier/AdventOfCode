package aoc2024.day06;

import java.io.*;
import java.util.*;

public class Day06 {

    public static Integer process() {
        Date start = new Date();

        PoleMap map = input();

        boolean inMap = true;
        while (inMap) {
            inMap = map.move();
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return map.loops;
    }

    private static PoleMap input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day06_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<List<Character>> input = new ArrayList<>();
        PoleMap map = new PoleMap();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        int j = 0;
        try {
            while ((strLine = reader.readLine()) != null) {
                List<Character> line = new ArrayList<>();
                for (int i = 0; i < strLine.length(); i++) {
                    if (strLine.charAt(i) == '^') {
                        map.x = i;
                        map.y = j;
                        line.add('.');
                    } else {
                        line.add(strLine.charAt(i));
                    }
                }
                input.add(line);
                j++;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        map.map = input;

        return map;
    }
}
