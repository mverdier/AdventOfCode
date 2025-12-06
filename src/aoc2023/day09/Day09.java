package aoc2023.day09;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Day09 {

    public static Long process() {
        Date start = new Date();

        List<History> histories = input();

        if (histories == null) {
            return null;
        }

        long total = 0L;

        for (History h : histories) {
            List<List<Integer>> lists = getLists(h);

            int newVal = getExtrapolatedValue(lists);

            total += newVal;
        }


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    public static Long process2() {
        Date start = new Date();

        List<History> histories = input();

        if (histories == null) {
            return null;
        }

        long total = 0L;

        for (History h : histories) {
            List<List<Integer>> lists = getLists(h);

            int newVal = getExtrapolatedValueBefore(lists);

            total += newVal;
        }


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<List<Integer>> getLists(History h) {
        List<List<Integer>> lists = new ArrayList<>();
        lists.add(h.getNumbers());
        boolean done = false;
        for (int i = 0; i < lists.size() && !done; i++) {
            List<Integer> nums = lists.get(i);

            List<Integer> newList = new ArrayList<>();
            done = true;
            for (int j = 0; j < nums.size(); j++) {
                if (j + 1 >= nums.size()) {
                    continue;
                }

                int diff = nums.get(j + 1) - nums.get(j);
                newList.add(diff);

                done = done && (diff == 0);
            }

            lists.add(newList);
        }

        return lists;
    }

    private static int getExtrapolatedValue(List<List<Integer>> lists) {
        int additionalNumber = 0;
        for (int i = lists.size() - 1; i >= 0; i--) {
            List<Integer> currentList = lists.get(i);

            additionalNumber = currentList.get(currentList.size() - 1) + additionalNumber;
        }

        return additionalNumber;
    }


    private static int getExtrapolatedValueBefore(List<List<Integer>> lists) {
        int additionalNumber = 0;
        for (int i = lists.size() - 1; i >= 0; i--) {
            List<Integer> currentList = lists.get(i);

            additionalNumber = currentList.get(0) - additionalNumber;
        }

        return additionalNumber;
    }

    private static List<History> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day09_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }


        List<History> histories = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                History history = new History();

                String[] strings = strLine.split(" ");
                for (String s : strings) {
                    history.addNumber(Integer.parseInt(s));
                }

                histories.add(history);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return histories;
    }
}
