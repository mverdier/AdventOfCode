package aoc2023.day02;

import java.io.*;
import java.util.*;

public class Day02 {
    public static Integer process() {
        Date start = new Date();

        HashMap<Integer, List<Pick>> sets = sets();

        int total = 0;
        for (Map.Entry<Integer, List<Pick>> entry : sets.entrySet()) {
            boolean valid = true;
            for (Pick pick : entry.getValue()) {
                if (pick.anyGreaterThanMax(14, 13, 12)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                total += entry.getKey();
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    public static Long process2() {
        Date start = new Date();

        HashMap<Integer, List<Pick>> sets = sets();

        long total = 0;
        for (Map.Entry<Integer, List<Pick>> entry : sets.entrySet()) {
            Pick power = new Pick();
            for (Pick pick : entry.getValue()) {
                if (pick.getBlue() > power.getBlue()) {
                    power.setBlue(pick.getBlue());
                }

                if (pick.getRed() > power.getRed()) {
                    power.setRed(pick.getRed());
                }

                if (pick.getGreen() > power.getGreen()) {
                    power.setGreen(pick.getGreen());
                }
            }

            total += power.getPower();
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static HashMap<Integer, List<Pick>> sets() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day02_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        HashMap<Integer, List<Pick>> output = new HashMap<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                System.out.println(strLine);
                String[] strings = strLine.split(":");

                List<Pick> picks = new ArrayList<>();
                String[] pickStrings = strings[1].split(";");

                for (String pick : pickStrings) {
                    Pick pickObject = new Pick();
                    String[] colours = pick.split(",");

                    for (String colour : colours) {
                        String[] elements = colour.split(" ");
                        switch (elements[elements.length - 1]) {
                            case "green":
                                pickObject.setGreen(Integer.parseInt(elements[elements.length - 2]));
                                continue;
                            case "red":
                                pickObject.setRed(Integer.parseInt(elements[elements.length - 2]));
                                continue;
                            case "blue":
                                pickObject.setBlue(Integer.parseInt(elements[elements.length - 2]));
                                continue;
                            default:
                                System.out.println("Error unknown colour " + elements[elements.length - 1]);
                        }
                    }

                    picks.add(pickObject);
                }

                int gameNumber = Integer.parseInt(strings[0].replaceAll("[^0-9]", ""));

                System.out.println("Game " + gameNumber);
                for (Pick pick : picks) {
                    System.out.println(pick.toString());
                }
                System.out.println("\n");

                output.put(gameNumber, picks);
            }

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return output;
    }
}
