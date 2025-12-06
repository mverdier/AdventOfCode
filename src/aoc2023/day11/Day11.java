package aoc2023.day11;

import util.Coords;

import java.io.*;
import java.util.*;

public class Day11 {

    public static Long process() {
        Date start = new Date();

        List<String> universe = input();

        if (universe == null) {
            return null;
        }
        List<String> expanded = expand(universe);

        List<Coords> galaxies = getGalaxies(expanded);

        long total = countDistances(galaxies);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<String> expand(List<String> universe) {
        List<String> expanded = new ArrayList<>();

        for (String line : universe) {
            expanded.add(line);
            if (! line.contains("#")) {
                expanded.add(line);
            }
        }

        for (int i = 0; i < expanded.get(0).length(); i++) {
            boolean expand = true;
            for (String line : expanded) {
                if (line.charAt(i) == '#') {
                    expand = false;
                }
            }

            if (expand) {
                for (int j = 0; j < expanded.size(); j++) {
                    String line = expanded.get(j);
                    expanded.set(j, new StringBuilder(line).insert(i, ".").toString());
                }
                i++;
            }
        }

        return expanded;
    }

    private static List<Coords> getGalaxies(List<String> universe) {
        List<Coords> coords = new ArrayList<>();

        for (int y = 0; y < universe.size(); y++) {
            String line = universe.get(y);

            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    coords.add(new Coords(x, y));
                }
            }
        }

        return coords;
    }

    private static long countDistances(List<Coords> galaxies) {
        long total = 0L;

        for (int i = 0; i < galaxies.size(); i++) {
            Coords origin = galaxies.get(i);

            for (int j = i + 1; j < galaxies.size(); j++) {
                Coords destination = galaxies.get(j);

                total += Math.abs(origin.x - destination.x);
                total += Math.abs(origin.y - destination.y);
            }
        }

        return total;
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day11_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }


        List<String> pipes = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                pipes.add(strLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return pipes;
    }






    public static Long process2() {
        Date start = new Date();

        List<String> universe = input();

        if (universe == null) {
            return null;
        }

        List<Integer> expandedColumns = countExpandedColumns(universe);
        List<Integer> expandedLines = countExpandedLines(universe);

        List<Coords> galaxies = getGalaxies(universe);

        long total = countDistances(galaxies, expandedColumns, expandedLines, 999999);

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static List<Integer> countExpandedColumns(List<String> universe) {
        List<Integer> expandedCols = new ArrayList<>();

        for (int i = 0; i < universe.get(0).length(); i++) {
            boolean expand = true;
            for (String line : universe) {
                if (line.charAt(i) == '#') {
                    expand = false;
                }
            }

            if (expand) {
                expandedCols.add(i);
            }
        }

        return expandedCols;
    }

    private static List<Integer> countExpandedLines(List<String> universe) {
        List<Integer> expandedRows = new ArrayList<>();

        for (int i = 0; i < universe.size(); i++) {
            if (! universe.get(i).contains("#")) {
                expandedRows.add(i);
            }
        }
        return expandedRows;
    }


    private static long countDistances(List<Coords> galaxies, List<Integer> expandedCols, List<Integer> expandedLines, int expandSize) {
        long total = 0L;

        for (int i = 0; i < galaxies.size(); i++) {
            Coords origin = galaxies.get(i);

            for (int j = i + 1; j < galaxies.size(); j++) {
                Coords destination = galaxies.get(j);

                total += distance(origin, destination, expandedCols, expandedLines, expandSize);
            }
        }

        return total;
    }

    private static long distance(Coords origin, Coords destination, List<Integer> expandedCols, List<Integer> expandedLines, int expandSize) {
        long x = Math.abs(origin.x - destination.x);
        if (origin.x != destination.x) {
            for (int i = 0; i < expandedCols.size(); i++) {
                if (origin.x < destination.x) {
                    if (origin.x < expandedCols.get(i) && expandedCols.get(i) < destination.x) {
                        x += expandSize;
                    }
                } else {
                    if (destination.x < expandedCols.get(i) && expandedCols.get(i) < origin.x) {
                        x += expandSize;
                    }
                }
            }
        }

        long y = Math.abs(origin.y - destination.y);
        if (origin.y != destination.y) {
            for (int i = 0; i < expandedLines.size(); i++) {
                if (origin.y < destination.y) {
                    if (origin.y < expandedLines.get(i) && expandedLines.get(i) < destination.y) {
                        y += expandSize;
                    }
                } else {
                    if (destination.y < expandedLines.get(i) && expandedLines.get(i) < origin.y) {
                        y += expandSize;
                    }
                }
            }
        }

        return x + y;
    }
}
