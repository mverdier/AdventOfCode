package aoc2024.day02;

import util.Pair;

import java.io.*;
import java.util.*;

public class Day02 {

    public static Integer process() {
        Date start = new Date();

        List<List<Integer>> input = input();

        if (input == null) {
            return null;
        }

        Integer total = 0;
        for (List<Integer> vals : input) {
            total += processReports(vals);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<List<Integer>> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day02_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<List<Integer>> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                String[] values = strLine.split(" ");
                List<Integer> line = new ArrayList<>();
                for (String val : values) {
                    line.add(Integer.valueOf(val));
                }

                input.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static int processReports(List<Integer> report) {
        List<Integer> copy = new ArrayList<>(report);
        Collections.sort(copy);

        if (! copy.equals(report)) {
            copy.sort(Collections.reverseOrder());

            if (! copy.equals(report)) {
                return 0;
            }
        }

        int previous;
        int next;

        for (int i = 1; i < report.size(); i++) {
            previous = report.get(i - 1);
            next = report.get(i);

            int diff = Math.abs(previous - next);
            if (diff < 1 || diff > 3) {
                return 0;
            }
        }



        return 1;
    }

    //=================

    public static Integer process2() {
        Date start = new Date();

        List<List<Integer>> input = input();

        if (input == null) {
            return null;
        }

        Integer total = 0;
        for (List<Integer> vals : input) {
            total += processReports2(vals);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static int processReports2(List<Integer> report) {
        if (processReports(report) == 1) {
            return 1;
        } else {
            for (int i = 0; i < report.size(); i++) {
                List<Integer> copy = new ArrayList<>(report);
                copy.remove(i);

                if (processReports(copy) == 1) {
                    return 1;
                }
            }
        }

        return 0;
    }

    private static int processReports3(List<Integer> report) {
        for (Integer val : report) {
            System.out.print(val + " ");
        }

        boolean penalty = false;
        List<Integer> copy = new ArrayList<>(report);
        Collections.sort(copy);

        if (! copy.equals(report)) {
            copy.sort(Collections.reverseOrder());

            if (! copy.equals(report)) {
                int removeIndex = removeAndRetry(report);

                if (removeIndex < 0) {
                    System.out.println("Unsafe");
                    return 0;
                } else {
                    report.remove(removeIndex);
                    penalty = true;
                }
            }
        }

        int previous;
        int next;

        for (int i = 1; i < report.size(); i++) {
            previous = report.get(i - 1);
            next = report.get(i);

            int diff = Math.abs(previous - next);
            if (diff < 1 || diff > 3) {
                if (!penalty) {
                    if (i + 1 >= report.size()) {
                        System.out.println("Safe");
                        return 1;
                    }
                    next = report.get(i + 1);
                    diff = Math.abs(previous - next);
                    i++;

                    if (diff < 1 || diff > 3) {
                        System.out.println("Unsafe");
                        return 0;
                    } else {
                        penalty = true;
                    }
                } else {
                    System.out.println("Unsafe");
                    return 0;
                }
            }
        }

        System.out.println("Safe");
        return 1;
    }

    private static int removeAndRetry(List<Integer> report) {
        for (int i = 0; i < report.size(); i++) {
            List<Integer> copy = new ArrayList<>(report);
            copy.remove(i);
            List<Integer> copySorted = new ArrayList<>(copy);

            Collections.sort(copySorted);

            if (! copy.equals(copySorted)) {
                copySorted.sort(Collections.reverseOrder());

                if (! copy.equals(copySorted)) {
                    continue;
                }
            }

            Set<Integer> copySet = new HashSet<>(copySorted);
            if (copySet.size() < copySorted.size()) {
                continue;
            }

            return i;
        }

        return -1;
    }
}
