package aoc2024.day07;

import util.Pair;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Day07 {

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
            stream = new FileInputStream("src/aoc2024/resources/day07_input.txt");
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
                List<Integer> comps = new ArrayList<>();
                String[] vals = strLine.split(": ");

                String[] numbers = vals[1].split(" ");
                for (String number : numbers) {
                    comps.add(Integer.valueOf(number));
                }

                input.add(new Pair<>(Long.valueOf(vals[0]), comps));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static Long process(Pair<Long, List<Integer>> row, int startIndex, Long startTotal) {
        List<Integer> nums = row.getRight();
        int size = nums.size();

        if (size == 1) {
            return Objects.equals(row.getLeft(), Long.valueOf(nums.getFirst())) ? row.getLeft() : 0L;
        }


        if (nums.size() == 2) {
            Long firstVal = Long.valueOf(nums.getFirst());
            Long lastVal = Long.valueOf(nums.getLast());

            Long add = firstVal + lastVal;

            if (! Objects.equals(add, row.getLeft())) {
                Long mult = firstVal * lastVal;

                if (mult.equals(row.getLeft())) {
                    return row.getLeft();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(firstVal).append(lastVal);
                    Long conc = Long.valueOf(sb.toString());

                    if (conc.equals(row.getLeft())) {
                        return row.getLeft();
                    } else {
                        return 0L;
                    }
                }
            } else {
                return row.getLeft();
            }
        } else if (startIndex == 0) {
            Long add = Long.valueOf(nums.getFirst()) + Long.valueOf(nums.get(1));

            Long val = process(row, 2, add);

            if (Objects.equals(val, row.getLeft())) {
                return val;
            } else {
                Long mult = Long.valueOf(nums.getFirst()) * Long.valueOf(nums.get(1));

                val = process(row, 2, mult);

                if (Objects.equals(val, row.getLeft())) {
                    return val;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(nums.getFirst()).append(Long.valueOf(nums.get(1)));
                    Long conc = Long.valueOf(sb.toString());

                    return process(row, 2, conc);
                }
            }
        } else if (startIndex == nums.size() -1) {
            Long lastVal = Long.valueOf(nums.getLast());

            Long add = startTotal + lastVal;

            if (! Objects.equals(add, row.getLeft())) {
                Long mult = startTotal * lastVal;

                if (mult.equals(row.getLeft())) {
                    return row.getLeft();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(startTotal).append(lastVal);
                    Long conc = Long.valueOf(sb.toString());

                    if (conc.equals(row.getLeft())) {
                        return row.getLeft();
                    } else {
                        return 0L;
                    }
                }
            } else {
                return row.getLeft();
            }
        } else {
            for (int i = startIndex; i < nums.size(); i++) {

                Long add = startTotal + Long.valueOf(nums.get(i));

                Long val = process(row, startIndex + 1, add);

                if (Objects.equals(val, row.getLeft())) {
                    return val;
                } else {
                    Long mult = startTotal * Long.valueOf(nums.get(i));

                    val = process(row, startIndex + 1, mult);
                    if (Objects.equals(val, row.getLeft())) {
                        return val;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(startTotal).append(nums.get(i));
                        Long conc = Long.valueOf(sb.toString());

                        return process(row, startIndex + 1, conc);
                    }
                }
            }
        }

        return 0L;
    }
}
