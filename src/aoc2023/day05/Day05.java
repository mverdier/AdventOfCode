package aoc2023.day05;

import java.io.*;
import java.util.*;

public class Day05 {

    public static Long process() {
        Date start = new Date();

        Almanach almanach = almanach();

        if (almanach == null) {
            return null;
        }

        long location = almanach.computeLowestLocation();

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return location;
    }

    private static Almanach almanach() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day05_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        Almanach almanach = new Almanach();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        String block = "";
        try {
            while ((strLine = reader.readLine()) != null) {

                if (strLine.isEmpty()) {
                    continue;
                }

                if (strLine.startsWith("seeds: ")) {
                    Long seedStart = null;
                    String[] strings = strLine.split(" ");
                    for (int i = 1; i < strings.length; i++) {
                        if (strings[i] != null) {
                            if (seedStart == null) {
                                seedStart = Long.parseLong(strings[i]);
                            } else {
                                almanach.addSeed(Arrays.asList(seedStart, Long.parseLong(strings[i])));
                                seedStart = null;
                            }
                        }
                    }

                    continue;
                }

                if (strLine.contains("seed-to-soil")) {
                    block = "soil";
                    continue;
                } else if (strLine.contains("soil-to-fertilizer")) {
                    block = "fertilizer";
                    continue;
                } else if (strLine.contains("fertilizer-to-water")) {
                    block = "water";
                    continue;
                } else if (strLine.contains("water-to-light")) {
                    block = "light";
                    continue;
                } else if (strLine.contains("light-to-temperature")) {
                    block = "temperature";
                    continue;
                } else if (strLine.contains("temperature-to-humidity")) {
                    block = "humidity";
                    continue;
                } else if (strLine.contains("humidity-to-location")) {
                    block = "location";
                    continue;
                }

                String[] strings = strLine.split(" ");
                Page page = new Page();
                page.setDestination(Long.parseLong(strings[0]));
                page.setSource(Long.parseLong(strings[1]));
                page.setRange(Long.parseLong(strings[2]));
                switch (block) {
                    case "soil":
                        almanach.addSeedToSoil(page);
                        break;
                    case "fertilizer":
                        almanach.addSoilToFertilizer(page);
                        break;
                    case "water":
                        almanach.addFertilizerToWater(page);
                        break;
                    case "light":
                        almanach.addWaterToLight(page);
                        break;
                    case "temperature":
                        almanach.addLightToTemperature(page);
                        break;
                    case "humidity":
                        almanach.addTemperatureToHumidity(page);
                        break;
                    case "location":
                        almanach.addHumidityToLocation(page);
                        break;
                    default:
                        System.out.println("Unknown block " + block);
                        break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return almanach;
    }
}
