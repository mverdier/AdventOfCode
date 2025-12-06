package aoc2023.day08;

import util.Pair;

import java.io.*;
import java.util.*;

public class Day08 {

    public static Integer process() {
        Date start = new Date();

        Directions directions = directions();

        if (directions == null) {
            return null;
        }

        Map<String, Pair<String, String>> map = directions.getIndications();
        Pair active = map.get("AAA");
        boolean done = false;
        int total = 0;
        int index = 0;
        while (!done) {
            if (index >= directions.getDirections().length()) {
                index = 0;
            }

            char dir = directions.getDirections().charAt(index);
            if (dir == 'L') {
                if (active.getLeft().equals("ZZZ")) {
                    done = true;
                }
                active = map.get(active.getLeft());
            } else {
                if (active.getRight().equals("ZZZ")) {
                    done = true;
                }
                active = map.get(active.getRight());
            }

            total++;
            index++;
        }


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static Directions directions() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day08_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        Directions directions = new Directions();
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {

                if (directions.getDirections() == null) {
                    directions.setDirections(strLine);
                    continue;
                }

                if (strLine.isEmpty()) {
                    continue;
                }

                String letters = strLine.replaceAll("[^A-Za-z]+", "");
                String start = letters.substring(0, 3);
                String left = letters.substring(3, 6);
                String right = letters.substring(6, 9);

                directions.addIndications(start, new Pair(left, right));


            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return directions;
    }





    public static Long process2() {
        Date start = new Date();

        Directions directions = directions();
        Map<String, Pair<String, String>> map = directions.getIndications();

        List<String> activeNodes = new ArrayList<>();

        for (Map.Entry<String, Pair<String, String>> entry : map.entrySet()) {
            if (entry.getKey().endsWith("A")) {
                activeNodes.add(entry.getKey());
            }
        }

        List<Long> rotationLengths = new ArrayList<>();

        for (String node : activeNodes) {
            List<Long> loops = new ArrayList<>();
            Pair active = map.get(node);

            System.out.println(node);
            boolean done = false;
            long total = 0;
            int index = 0;
            while (!done) {
                if (index >= directions.getDirections().length()) {
                    index = 0;
                }

                char dir = directions.getDirections().charAt(index);
                if (dir == 'L') {
                    if (((String) active.getLeft()).endsWith("Z")) {
                        loops.add(total);
                        System.out.println(total);
                    }
                    active = map.get(((String) active.getLeft()));
                } else {
                    if (((String) active.getRight()).endsWith("Z")) {
                        loops.add(total);
                        System.out.println(total);
                    }
                    active = map.get(((String) active.getRight()));
                }

                total++;
                index++;

                if (loops.size() >= 10) {
                    done = true;
                    rotationLengths.add(loops.get(9) - loops.get(8));
                }
            }
        }

        long total = lcm(rotationLengths);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static long lcm(long a, long b)
    {
        return a * (b / gcd(a, b));
    }

    private static long lcm(List<Long> input)
    {
        long result = input.get(0);
        for(int i = 1; i < input.size(); i++) result = lcm(result, input.get(i));
        return result;
    }

    private static long gcd(long a, long b)
    {
        while (b > 0)
        {
            long temp = b;
            b = a % b; // % is remainder
            a = temp;
        }
        return a;
    }
}
