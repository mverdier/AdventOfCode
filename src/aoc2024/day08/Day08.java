package aoc2024.day08;

import util.Coords;
import util.Pair;

import java.io.*;
import java.util.*;

public class Day08 {

    public static int process() {
        Date start = new Date();


        Long total = 0L;
        List<String> input = input();

        Map<Character, List<Coords>> charMap = charMap(input);

        Set<Coords> antinodes = processAntinodes(charMap, input);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()) + " ms");

        printMap(input, antinodes);

        return antinodes.size();
    }

    private static void printMap(List<String> input, Set<Coords> antinodes) {
        for (Coords coords : antinodes) {
            String line = input.get(coords.y);
            String newLine = line.substring(0, coords.x) + '#' + line.substring(coords.x + 1);
            input.set(coords.y, newLine);
        }

        for (String line : input) {
            System.out.println(line);
        }
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2024/resources/day08_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<String> input = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        int j = 0;
        try {
            while ((strLine = reader.readLine()) != null) {
                input.add(strLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return input;
    }

    private static Map<Character, List<Coords>> charMap(List<String> map) {
        Map<Character, List<Coords>> charMap = new HashMap<>();

        for (int j = 0; j < map.size(); j++) {
            String line = map.get(j);

            for (int i = 0; i < line.length(); i++) {
                Character c = line.charAt(i);

                if (c != '.') {
                    List<Coords> coords = charMap.get(c);
                    if (coords == null) {
                        coords = new ArrayList<>();
                    }

                    coords.add(new Coords(i, j));
                    charMap.put(c, coords);
                }
            }
        }

        return charMap;
    }

    private static Set<Coords> processAntinodes(Map<Character, List<Coords>> map, List<String> fullMap) {
        Set<Coords> antinodes = new HashSet<>();

        for (Map.Entry<Character, List<Coords>> entry : map.entrySet()) {
            List<Coords> coords = entry.getValue();
            for (int i = 0; i < coords.size(); i++) {
                Coords first = coords.get(i);

                for (int j = i + 1; j < coords.size(); j++) {
                    Coords second = coords.get(j);

                    List<Coords> res = getAntinodes(first, second, fullMap);

                    for (Coords in : res) {
                        if (checkInRange(in, fullMap)) {
                            antinodes.add(in);
                        }
                    }
                }
            }
        }

        return antinodes;
    }

    private static List<Coords> getAntinodes(Coords first, Coords second, List<String> fullMap) {
        int xDiff = first.x > second.x ? first.x - second.x : second.x - first.x;
        int yDiff = first.y > second.y ? first.y - second.y : second.y - first.y;

        List<Coords> coords = new ArrayList<>();
        coords.add(first);
        coords.add(second);
        Coords tempCoords = first.copy();
        Coords tempCoords2 = second.copy();
        while (checkInRange(tempCoords, fullMap) || checkInRange(tempCoords2, fullMap)) {
            if (first.x > second.x && first.y > second.y) {
                tempCoords = new Coords(tempCoords.x + xDiff, tempCoords.y + yDiff);
                tempCoords2 = new Coords(tempCoords2.x - xDiff, tempCoords2.y - yDiff);

            } else if (first.x < second.x && first.y > second.y) {
                tempCoords = new Coords(tempCoords.x - xDiff, tempCoords.y + yDiff);
                tempCoords2 = new Coords(tempCoords2.x + xDiff, tempCoords2.y - yDiff);

            } else if (first.x > second.x && first.y < second.y) {
                tempCoords = new Coords(tempCoords.x + xDiff, tempCoords.y - yDiff);
                tempCoords2 = new Coords(tempCoords2.x - xDiff, tempCoords2.y + yDiff);

            } else { //if (first.x < second.x && first.y < second.y) {
                tempCoords = new Coords(tempCoords.x - xDiff, tempCoords.y - yDiff);
                tempCoords2 = new Coords(tempCoords2.x + xDiff, tempCoords2.y + yDiff);
            }

            coords.add(tempCoords.copy());
            coords.add(tempCoords2.copy());
        }

        return coords;
    }

    private static boolean checkInRange(Coords coords, List<String> map) {
        return coords.x >= 0 && coords.y >= 0 && coords.y < map.size() && coords.x < map.getFirst().length();
    }
}