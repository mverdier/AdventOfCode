package aoc2023.day06;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Day06 {

    public static Long process() {
        Date start = new Date();

        List<Race> races = races();

        if (races == null) {
            return null;
        }

        long total = 1;
        for (Race race : races) {
            total *= amountOfWays(race);
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }


    private static int amountOfWays(Race race) {
        int ways = 0;
        for (long i = 0; i < race.getTime(); i++) {
            if (i * (race.getTime() - i) >= race.getDistance()) {
                ways++;
            }
        }
        return ways;
    }


    private static List<Race> races() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day06_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Race> races = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                int index = 0;
                if (strLine.contains("Time")) {
                    String[] strings = strLine.split(" ");

                    for (int i = 1; i < strings.length; i++) {
                        if (! strings[i].isEmpty()) {
                            Race race = new Race();
                            race.setTime(Long.parseLong(strings[i]));
                            races.add(race);
                        }
                    }
                } else {
                    String[] strings = strLine.split(" ");

                    for (int i = 1; i < strings.length; i++) {
                        if (! strings[i].isEmpty()) {
                            Race race = races.get(index);
                            race.setDistance(Long.parseLong(strings[i]));
                            index++;
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return races;
    }





    public static Long process2() {
        Date start = new Date();

        Race race = race();

        long total = amountOfWays(race);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static Race race() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day06_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        Race race = new Race();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                int index = 0;
                if (strLine.contains("Time")) {
                    String[] strings = strLine.split(" ");
                    StringBuilder sb = new StringBuilder();

                    for (int i = 1; i < strings.length; i++) {
                        if (! strings[i].isEmpty()) {
                            sb.append(strings[i]);
                        }
                    }
                    race.setTime(Long.parseLong(sb.toString()));
                } else {
                    String[] strings = strLine.split(" ");
                    StringBuilder sb = new StringBuilder();

                    for (int i = 1; i < strings.length; i++) {
                        if (! strings[i].isEmpty()) {
                            sb.append(strings[i]);
                        }
                    }

                    race.setDistance(Long.parseLong(sb.toString()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return race;
    }
}
